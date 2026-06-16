#!/usr/bin/env python3
"""Generate HOS-QA-Testing-Flow.pdf from structured content."""

from pathlib import Path

try:
    from fpdf import FPDF
except ImportError:
    raise SystemExit("Installing fpdf2...") from None


class HosQaPdf(FPDF):
    def header(self):
        self.set_font("Helvetica", "B", 11)
        self.set_text_color(40, 40, 40)
        self.cell(0, 8, "HOS QA Testing Flow", align="C", new_x="LMARGIN", new_y="NEXT")
        self.set_font("Helvetica", "", 8)
        self.set_text_color(100, 100, 100)
        self.cell(0, 5, "Mobile App + Portal / Website  |  June 2026", align="C", new_x="LMARGIN", new_y="NEXT")
        self.ln(4)
        self.set_draw_color(180, 180, 180)
        self.line(10, self.get_y(), 200, self.get_y())
        self.ln(6)

    def footer(self):
        self.set_y(-12)
        self.set_font("Helvetica", "I", 8)
        self.set_text_color(120, 120, 120)
        self.cell(0, 8, f"Page {self.page_no()}/{{nb}}", align="C")

    def section_title(self, title: str):
        self.ln(4)
        self.set_fill_color(41, 98, 255)
        self.set_text_color(255, 255, 255)
        self.set_font("Helvetica", "B", 10)
        self.cell(0, 8, f"  {title}", new_x="LMARGIN", new_y="NEXT", fill=True)
        self.ln(3)
        self.set_text_color(30, 30, 30)

    def body_text(self, text: str):
        self.set_font("Helvetica", "", 9)
        self.multi_cell(0, 5, text)
        self.ln(2)

    def bullet(self, text: str, indent: int = 0):
        self.set_font("Helvetica", "", 9)
        x = 12 + indent
        self.set_x(x)
        self.cell(4, 5, chr(149))
        self.multi_cell(0, 5, text)

    def step_table(self, rows: list[tuple[str, str]], col1_w: float = 18):
        self.set_font("Helvetica", "B", 8)
        self.set_fill_color(240, 240, 240)
        self.cell(col1_w, 6, "Step", border=1, fill=True)
        self.cell(0, 6, "Action", border=1, fill=True, new_x="LMARGIN", new_y="NEXT")
        self.set_font("Helvetica", "", 8)
        for step, action in rows:
            self.cell(col1_w, 6, step, border=1)
            self.multi_cell(0, 6, action, border=1)
            if self.get_y() > 270:
                self.add_page()
        self.ln(3)


def build_pdf(output: Path) -> None:
    pdf = HosQaPdf()
    pdf.alias_nb_pages()
    pdf.set_auto_page_break(auto=True, margin=14)
    pdf.add_page()

    pdf.set_font("Helvetica", "B", 14)
    pdf.set_text_color(30, 30, 30)
    pdf.cell(0, 10, "HOS QA Testing Flow", new_x="LMARGIN", new_y="NEXT", align="C")
    pdf.set_font("Helvetica", "", 10)
    pdf.cell(0, 6, "End-to-end manual QA — Mobile App + Portal", new_x="LMARGIN", new_y="NEXT", align="C")
    pdf.ln(6)

    pdf.section_title("Quick Reference Flow")
    flow = (
        "Dev Build -> Invalid Login + Forgot Password -> Valid Login + Onboarding + "
        "Dashboard -> Side Menu (UI/func) + Portal parallel -> Log Report events -> "
        "DD/MF + intermediate logs (background/foreground 1 hr) -> ODND & PC pop-ups "
        "(3 each) + Portal -> Bottom nav + log edits + Portal -> Dark theme + other ELD -> "
        "Portal CSV -> FMCSA -> validate sequence ID, odometer, vehicle miles"
    )
    pdf.body_text(flow)

    pdf.section_title("Phase 1 — Build Install and Negative Login")
    pdf.step_table([
        ("1.1", "Install the build provided by Development"),
        ("1.2", "Login with invalid credentials; test different login scenarios"),
        ("1.3", "Verify Forgot Password page"),
    ])

    pdf.section_title("Phase 2 — Valid Login, Onboarding, Dashboard, Side Menu")
    pdf.step_table([
        ("2.1", "Login with valid credentials"),
        ("2.2", "Validate all onboarding pages"),
        ("2.3", "Dashboard: syncing, truck/trailer, co-driver, all sections"),
        ("2.4", "Side menu: UI and functionality (see page list below)"),
        ("2.5", "IN PARALLEL: Verify app actions reflect on portal"),
    ])
    pdf.body_text("Side menu — UI + functionality unless noted:")
    pages = [
        "DVIR, Loadsheet, Fuel Purchase, Log Report, Exception",
        "Unidentified Trip: Only UI for manual and functionality will check on Car Testing. Signature, User Manual, Video Tutorial",
        "Explore More Tech, Send Analysis Data, ELD Debug Report, Fault Code",
        "Settings, About, Login, Exit",
    ]
    for p in pages:
        pdf.bullet(p)

    pdf.section_title("Phase 3 — Event-Related Logs")
    pdf.step_table([("3.1", "Check all event-related logs under Log Report")])

    pdf.section_title("Phase 4 — Generated Logs and Intermediate Logs")
    pdf.body_text("Path A — After Driving -> DD/MF:")
    pdf.step_table([
        ("4.1", "After Driving, generate DD/MF log. Expected: log in Log Report"),
        ("4.2", "After MF logged -> background 1 hr. Expected: intermediate log in Log Report"),
        ("4.3", "After MF logged -> foreground 1 hr. Expected: intermediate log in Log Report"),
    ])
    pdf.body_text("Path B — After Driving -> DD logged -> DD cleared:")
    pdf.step_table([
        ("4.4", "Generate DD logged and DD cleared. Expected: logs in Log Report"),
        ("4.5", "After DD cleared -> background 1 hr. Expected: intermediate log"),
        ("4.6", "After DD cleared -> foreground 1 hr. Expected: intermediate log"),
    ])

    pdf.section_title("Phase 5 — ODND and PC Pop-ups + Portal Sync")
    pdf.body_text("ODND pop-up (3 conditions):")
    for item in [
        "Switch to ODND manually",
        "Continue Driving",
        "Auto switch to ODND",
    ]:
        pdf.bullet(item)
    pdf.body_text("PC — Personal Conveyance pop-up (3 conditions):")
    for item in [
        "Switch out from Personal Use manually",
        "Continue Personal Use",
        "Auto switch to default Driving event",
    ]:
        pdf.bullet(item)
    pdf.body_text("Throughout Phase 5: verify all logs sync correctly with the portal.")

    pdf.section_title("Phase 6 — Bottom Navigation + Log Edits + Portal")
    pdf.step_table([
        ("6.1", "Self-Inspection, Certification, Roadside Inspection — UI and functionality"),
        ("6.2", "IN PARALLEL: Verify app actions on portal"),
        ("6.3", "Self-Inspection edits: split log, edit duty status, annotation"),
        ("6.4", "Confirm logs match portal and sync is correct"),
    ])

    pdf.section_title("Phase 7 — Dark Theme and Second ELD Device")
    pdf.step_table([
        ("7.1", "Switch to dark theme"),
        ("7.2", "Repeat core flows with a different ELD device"),
    ])

    pdf.section_title("Phase 8 — FMCSA CSV Validation")
    pdf.step_table([
        ("8.1", "Generate CSV report from portal"),
        ("8.2", "Upload report to FMCSA"),
        ("8.3", "Compare logs; validate sequence ID, odometer, and vehicle miles"),
    ])

    pdf.section_title("Portal Sync Checkpoints (Parallel)")
    for item in [
        "Phase 2 — Side menu and dashboard actions",
        "Phase 5 — ODND / PC pop-up logs",
        "Phase 6 — Bottom navigation and Self-Inspection edits",
    ]:
        pdf.bullet(item)

    pdf.section_title("Glossary")
    glossary = [
        ("HOS", "Hours of Service"),
        ("ELD", "Electronic Logging Device"),
        ("DD", "Duty status (Driving-related)"),
        ("MF", "Manual / form-related log"),
        ("ODND", "On Duty Not Driving"),
        ("PC", "Personal Conveyance"),
        ("DVIR", "Driver Vehicle Inspection Report"),
        ("FMCSA", "Federal Motor Carrier Safety Administration"),
    ]
    pdf.set_font("Helvetica", "", 8)
    for term, meaning in glossary:
        pdf.set_font("Helvetica", "B", 8)
        pdf.cell(22, 5, term)
        pdf.set_font("Helvetica", "", 8)
        pdf.cell(0, 5, meaning, new_x="LMARGIN", new_y="NEXT")

    pdf.output(str(output))
    print(f"Created: {output}")


if __name__ == "__main__":
    out = Path(__file__).parent / "HOS-QA-Testing-Flow.pdf"
    build_pdf(out)
