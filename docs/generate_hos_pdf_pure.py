#!/usr/bin/env python3
"""Minimal PDF generator (stdlib only) for HOS QA Testing Flow."""

from pathlib import Path


def escape_pdf(s: str) -> str:
    return s.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)")


def wrap_lines(text: str, max_chars: int = 92) -> list[str]:
    lines: list[str] = []
    for paragraph in text.split("\n"):
        if not paragraph.strip():
            lines.append("")
            continue
        words = paragraph.split()
        current: list[str] = []
        length = 0
        for word in words:
            add = len(word) + (1 if current else 0)
            if length + add > max_chars and current:
                lines.append(" ".join(current))
                current = [word]
                length = len(word)
            else:
                current.append(word)
                length += add
        if current:
            lines.append(" ".join(current))
    return lines


CONTENT = r"""
HOS QA TESTING FLOW
Mobile App + Portal / Website | June 2026

QUICK REFERENCE FLOW
Dev Build -> Invalid Login + Forgot Password -> Valid Login + Onboarding +
Dashboard -> Side Menu + Portal (parallel) -> Log Report events ->
DD/MF + intermediate logs (bg/fg 1 hr) -> ODND & PC pop-ups + Portal ->
Bottom nav + log edits + Portal -> Dark theme + other ELD ->
Portal CSV -> FMCSA -> validate sequence ID, odometer, vehicle miles

PHASE 1 - BUILD INSTALL AND NEGATIVE LOGIN
1.1 Install build from Development
1.2 Invalid credentials + different login scenarios
1.3 Verify Forgot Password page

PHASE 2 - VALID LOGIN, ONBOARDING, DASHBOARD, SIDE MENU
2.1 Login with valid credentials
2.2 Validate all onboarding pages
2.3 Dashboard: syncing, truck/trailer, co-driver, all sections
2.4 Side menu UI and functionality (see list)
2.5 IN PARALLEL: App actions reflected on portal

Side menu (UI + functionality unless noted):
DVIR, Loadsheet, Fuel Purchase, Log Report, Exception,
Unidentified Trip: Only UI for manual and functionality will check on Car Testing. Signature, User Manual, Video Tutorial,
Explore More Tech, Send Analysis Data, ELD Debug Report, Fault Code,
Settings, About, Login, Exit

PHASE 3 - EVENT-RELATED LOGS
3.1 Check all event-related logs under Log Report

PHASE 4 - GENERATED LOGS AND INTERMEDIATE LOGS
Path A - After Driving -> DD/MF:
4.1 After Driving, generate DD/MF log
4.2 After MF logged -> background 1 hour -> intermediate log in Log Report
4.3 After MF logged -> foreground 1 hour -> intermediate log in Log Report

Path B - After Driving -> DD logged -> DD cleared:
4.4 Generate DD logged and DD cleared
4.5 After DD cleared -> background 1 hour -> intermediate log
4.6 After DD cleared -> foreground 1 hour -> intermediate log

PHASE 5 - ODND AND PC POP-UPS + PORTAL SYNC
ODND (3): Manual switch to ODND | Continue Driving | Auto switch to ODND
PC (3): Manual switch out | Continue Personal Use | Auto switch to Driving
Verify all logs sync correctly with portal throughout Phase 5.

PHASE 6 - BOTTOM NAVIGATION + LOG EDITS + PORTAL
6.1 Self-Inspection, Certification, Roadside Inspection - UI and functionality
6.2 IN PARALLEL: Verify app actions on portal
6.3 Self-Inspection edits: split log, edit duty status, annotation
6.4 Confirm logs match portal and sync is correct

PHASE 7 - DARK THEME AND SECOND ELD DEVICE
7.1 Switch to dark theme
7.2 Repeat core flows with different ELD device

PHASE 8 - FMCSA CSV VALIDATION
8.1 Generate CSV report from portal
8.2 Upload report to FMCSA
8.3 Compare logs: sequence ID, odometer, vehicle miles

PORTAL SYNC CHECKPOINTS (PARALLEL)
- Phase 2: Side menu and dashboard actions
- Phase 5: ODND / PC pop-up logs
- Phase 6: Bottom navigation and Self-Inspection edits

GLOSSARY
HOS - Hours of Service | ELD - Electronic Logging Device
DD - Duty status (Driving-related) | MF - Manual/form-related log
ODND - On Duty Not Driving | PC - Personal Conveyance
DVIR - Driver Vehicle Inspection Report
FMCSA - Federal Motor Carrier Safety Administration
""".strip()


def build_pdf_bytes(lines: list[str]) -> bytes:
    # US Letter, 12pt, ~46 lines per page
    lines_per_page = 46
    pages: list[list[str]] = []
    for i in range(0, len(lines), lines_per_page):
        pages.append(lines[i : i + lines_per_page])

    objects: list[bytes] = []
    kids: list[int] = []

    def add_obj(data: bytes) -> int:
        objects.append(data)
        return len(objects)

    font_obj = add_obj(b"<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>")

    for page_lines in pages:
        content_lines = ["BT", "/F1 10 Tf", "50 750 Td", "14 TL"]
        first = True
        for line in page_lines:
            safe = escape_pdf(line if line else " ")
            if first:
                content_lines.append(f"({safe}) Tj")
                first = False
            else:
                content_lines.append("T*")
                content_lines.append(f"({safe}) Tj")
        content_lines.append("ET")
        stream = "\n".join(content_lines).encode("latin-1", errors="replace")
        content_obj = add_obj(
            f"<< /Length {len(stream)} >>\nstream\n".encode()
            + stream
            + b"\nendstream"
        )
        page_obj = add_obj(
            f"<< /Type /Page /Parent 0 0 R /MediaBox [0 0 612 792] "
            f"/Contents {content_obj} 0 R "
            f"/Resources << /Font << /F1 {font_obj} 0 R >> >> >>".encode()
        )
        kids.append(page_obj)

    # Fix page parent refs after we know pages_id
    pages_id = add_obj(
        f"<< /Type /Pages /Kids [{' '.join(f'{k} 0 R' for k in kids)}] /Count {len(kids)} >>".encode()
    )
    # Rebuild page objects with correct parent - simpler: single pass with known pages_id
    # Redo with two-pass for correctness
    return _build_two_pass(lines, lines_per_page)


def _build_two_pass(all_lines: list[str], lines_per_page: int) -> bytes:
    chunks = [all_lines[i : i + lines_per_page] for i in range(0, len(all_lines), lines_per_page)]
    if not chunks:
        chunks = [[]]

    parts: list[bytes] = []
    xref_positions: list[int] = []

    def emit(obj_num: int, body: bytes):
        xref_positions.append(sum(len(p) for p in parts))
        parts.append(f"{obj_num} 0 obj\n".encode() + body + b"\nendobj\n")

    emit(1, b"<< /Type /Catalog /Pages 2 0 R >>")

    page_obj_nums: list[int] = []
    content_obj_nums: list[int] = []
    next_num = 3

    font_num = next_num
    emit(font_num, b"<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>")
    next_num += 1

    for chunk in chunks:
        content_lines = ["BT", f"/F{font_num} 10 Tf", "48 760 Td", "13.5 TL"]
        first = True
        for line in chunk:
            safe = escape_pdf(line if line else " ")
            if first:
                content_lines.append(f"({safe}) Tj")
                first = False
            else:
                content_lines.append("T*")
                content_lines.append(f"({safe}) Tj")
        content_lines.append("ET")
        stream = "\n".join(content_lines).encode("latin-1", errors="replace")
        cnum = next_num
        emit(cnum, f"<< /Length {len(stream)} >>\nstream\n".encode() + stream + b"\nendstream")
        content_obj_nums.append(cnum)
        next_num += 1

        pnum = next_num
        emit(
            pnum,
            f"<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Contents {cnum} 0 R "
            f"/Resources << /Font << /F{font_num} {font_num} 0 R >> >> >>".encode(),
        )
        page_obj_nums.append(pnum)
        next_num += 1

    kids_ref = " ".join(f"{n} 0 R" for n in page_obj_nums)
    # Insert pages object at obj 2 - rebuild header
    parts = []
    xref_positions = []

    def emit2(obj_num: int, body: bytes):
        xref_positions.append(sum(len(p) for p in parts))
        parts.append(f"{obj_num} 0 obj\n".encode() + body + b"\nendobj\n")

    emit2(1, b"<< /Type /Catalog /Pages 2 0 R >>")
    emit2(2, f"<< /Type /Pages /Kids [{kids_ref}] /Count {len(page_obj_nums)} >>".encode())

    obj_num = 3
    emit2(obj_num, b"<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>")
    font_num = obj_num
    obj_num += 1

    for chunk in chunks:
        content_lines = ["BT", f"/F{font_num} 10 Tf", "48 760 Td", "13.5 TL"]
        first = True
        for line in chunk:
            safe = escape_pdf(line if line else " ")
            if first:
                content_lines.append(f"({safe}) Tj")
                first = False
            else:
                content_lines.append("T*")
                content_lines.append(f"({safe}) Tj")
        content_lines.append("ET")
        stream = "\n".join(content_lines).encode("latin-1", errors="replace")
        cnum = obj_num
        emit2(cnum, f"<< /Length {len(stream)} >>\nstream\n".encode() + stream + b"\nendstream")
        obj_num += 1
        pnum = obj_num
        emit2(
            pnum,
            f"<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Contents {cnum} 0 R "
            f"/Resources << /Font << /F1 {font_num} 0 R >> >> >>".encode(),
        )
        obj_num += 1

    total_objs = obj_num
    body = b"".join(parts)
    xref_start = len(body)
    xref = [b"xref\n", f"0 {total_objs}\n".encode(), b"0000000000 65535 f \n"]
    for pos in xref_positions:
        xref.append(f"{pos:010d} 00000 n \n".encode())
    trailer = (
        f"trailer\n<< /Size {total_objs} /Root 1 0 R >>\n"
        f"startxref\n{xref_start}\n%%EOF\n"
    ).encode()
    return b"%PDF-1.4\n" + body + b"".join(xref) + trailer


def main():
    lines = wrap_lines(CONTENT, 88)
    pdf_bytes = _build_two_pass(lines, 46)
    out = Path(__file__).parent / "HOS-QA-Testing-Flow.pdf"
    out.write_bytes(pdf_bytes)
    print(f"Created: {out} ({len(pdf_bytes)} bytes, {out.stat().st_size})")


if __name__ == "__main__":
    main()
