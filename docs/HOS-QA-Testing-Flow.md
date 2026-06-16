# HOS QA Testing Flow

**Product:** HOS Mobile App + Portal / Website  
**Purpose:** End-to-end manual QA flow for team reference  
**Last updated:** June 2026

---

## Quick reference diagram

```mermaid
flowchart LR
    DEV[Dev build] --> NEG[Invalid login + Forgot password]
    NEG --> POS[Valid login + Onboarding + Dashboard]
    POS --> MENU[Side menu UI/func + Portal parallel]
    MENU --> LOGS[Log Report events]
    LOGS --> GEN[DD/MF + intermediate logs<br/>background & foreground 1 hr]
    GEN --> POP[ODND & PC pop-ups x3 each + Portal]
    POP --> BOTTOM[Bottom nav + log edits + Portal]
    BOTTOM --> DARK[Dark theme + other ELD device]
    DARK --> FMCSA[Portal CSV → FMCSA → compare IDs/miles]
```

---

## Detailed flow diagram

```mermaid
flowchart TB
    subgraph P1["Phase 1 — Build & Login (Negative)"]
        A1[Install build from Development]
        A2[Test login with invalid credentials<br/>and multiple scenarios]
        A3[Verify Forgot Password page]
        A1 --> A2 --> A3
    end

    subgraph P2["Phase 2 — Login (Positive), Onboarding & App + Portal"]
        B1[Login with valid credentials]
        B2[Validate all onboarding pages]
        B3[Dashboard: syncing, truck/trailer,<br/>co-driver, and all sections]
        B4[Side menu — UI & functionality]
        B5[Portal sync in parallel<br/>app actions ↔ portal]
        B1 --> B2 --> B3 --> B4
        B4 --> B5
    end

    subgraph P2M["Side menu pages"]
        M1[DVIR · Loadsheet · Fuel Purchase]
        M2[Log Report · Exception]
        M3[Only UI of Unidentified Trip for manual and Functionality will check on Car Testing]
        M4[Signature · User Manual · Video Tutorial]
        M5[Explore More Tech · Send Analysis Data]
        M6[ELD Debug Report · Fault Code]
        M7[Settings · About · Login · Exit]
    end

    B4 --> P2M

    subgraph P3["Phase 3 — Log Report (Events)"]
        C1[Review all event-related logs<br/>under Log Report]
    end

    subgraph P4["Phase 4 — Generated logs & intermediate logs"]
        D1[After Driving → generate DD/MF log]
        D2[MF logged → background 1 hr →<br/>intermediate log on Log Report?]
        D3[MF logged → foreground 1 hr →<br/>intermediate log on Log Report?]
        D4[After Driving → DD logged → DD cleared]
        D5[DD cleared → background 1 hr →<br/>intermediate log on Log Report?]
        D6[DD cleared → foreground 1 hr →<br/>intermediate log on Log Report?]
        D1 --> D2 --> D3
        D4 --> D5 --> D6
    end

    subgraph P5["Phase 5 — ODND & PC pop-ups + Portal"]
        E1[ODND pop-up — 3 conditions]
        subgraph PC_POP["PC pop-up — 3 conditions"]
            P1[Manual switch out of Personal Use]
            P2[Continue Personal Use]
            P3[Auto switch to default Driving event]
        end
        E3[Verify every log syncs with portal]
        E1 --> E3
        P1 --> P2 --> P3 --> E3
    end

    subgraph P5ODND["ODND conditions"]
        O1[Manual switch to ODND]
        O2[Continue Driving]
        O3[Auto switch to ODND]
    end

    E1 --> P5ODND

    subgraph P6["Phase 6 — Bottom navigation + log edits + Portal"]
        F1[Self-Inspection · Certification ·<br/>Roadside Inspection — UI & functionality]
        F2[Edit logs from Self-Inspection:<br/>split log, edit duty status, annotation]
        F3[Verify logs sync with portal]
        F1 --> F2 --> F3
    end

    subgraph P7["Phase 7 — Dark theme & second ELD"]
        G1[Switch to dark theme]
        G2[Repeat core flows with a different ELD device]
        G1 --> G2
    end

    subgraph P8["Phase 8 — FMCSA CSV validation"]
        H1[Generate CSV report from portal]
        H2[Upload report to FMCSA]
        H3[Compare app/portal logs vs FMCSA:<br/>sequence ID, odometer, vehicle miles]
        H1 --> H2 --> H3
    end

    A3 --> B1
    B5 --> C1
    C1 --> D1
    C1 --> D4
    D3 --> E1
    D6 --> E1
    E3 --> F1
    F3 --> G1
    G2 --> H1
```

---

## Written test flow (corrected)

### Phase 1 — Build install and negative login

| Step | Action |
|------|--------|
| 1.1 | Install the build provided by Development |
| 1.2 | Try to log in with **invalid credentials** and test login with **different scenarios** |
| 1.3 | Check the **Forgot Password** page |

### Phase 2 — Positive login, onboarding, dashboard, and side menu (with portal)

| Step | Action |
|------|--------|
| 2.1 | Log in with **valid credentials** |
| 2.2 | Validate **all pages** in the **onboarding** flow |
| 2.3 | On **dashboard**, check every section: syncing, truck/trailer selection, co-driver, etc. |
| 2.4 | Check **UI and functionality** of all **side menu** pages (see table below) |
| 2.5 | **In parallel:** verify actions on the **app** are reflected on the **portal** |

**Side menu coverage**

| Page | Test depth |
|------|------------|
| DVIR | UI + functionality |
| Loadsheet | UI + functionality |
| Fuel Purchase | UI + functionality |
| Log Report | UI + functionality |
| Exception | UI + functionality |
| Unidentified Trip | Only UI for manual; functionality will check on Car Testing |
| Signature | UI + functionality |
| User Manual | UI + functionality |
| Video Tutorial | UI + functionality |
| Explore More Tech | UI + functionality |
| Send Analysis Data | UI + functionality |
| ELD Debug Report | UI + functionality |
| Fault Code | UI + functionality |
| Settings | UI + functionality |
| About | UI + functionality |
| Login | UI + functionality |
| Exit | UI + functionality |

### Phase 3 — Event-related logs

| Step | Action |
|------|--------|
| 3.1 | Check **all event-related logs** under **Log Report** |

### Phase 4 — Generated logs and intermediate log scenarios

**Path A — After Driving → DD/MF**

| Step | Action | Expected |
|------|--------|----------|
| 4.1 | After Driving event, generate **DD/MF** log | Log appears in Log Report |
| 4.2 | After **MF** logged → app in **background 1 hour** | Intermediate log appears in Log Report |
| 4.3 | After **MF** logged → app in **foreground 1 hour** | Intermediate log appears in Log Report |

**Path B — After Driving → DD logged → DD cleared**

| Step | Action | Expected |
|------|--------|----------|
| 4.4 | After Driving, generate **DD logged** and **DD cleared** | Logs appear in Log Report |
| 4.5 | After **DD cleared** → app in **background 1 hour** | Intermediate log appears in Log Report |
| 4.6 | After **DD cleared** → app in **foreground 1 hour** | Intermediate log appears in Log Report |

### Phase 5 — ODND and PC pop-ups (with portal sync)

**ODND pop-up — three conditions**

1. Switch to ODND **manually**
2. **Continue Driving**
3. **Auto** switch to ODND

**PC (Personal Conveyance) pop-up — three conditions**

1. Switch out from Personal Use **manually**
2. **Continue** Personal Use
3. **Auto** switch to default Driving event

**Throughout Phase 5:** verify all logs **sync correctly with the portal**.

### Phase 6 — Bottom navigation (with portal and log edits)

| Step | Action |
|------|--------|
| 6.1 | Check **UI and functionality**: Self-Inspection, Certification, Roadside Inspection |
| 6.2 | **In parallel:** verify app actions on the **portal** |
| 6.3 | From **Self-Inspection**, edit logs: **split log**, **edit duty status**, **annotation** |
| 6.4 | Confirm logs match **portal** and sync is correct |

### Phase 7 — Dark theme and second ELD device

| Step | Action |
|------|--------|
| 7.1 | Switch to **dark theme** |
| 7.2 | Repeat core flows with a **different ELD device** |

### Phase 8 — FMCSA CSV validation

| Step | Action |
|------|--------|
| 8.1 | Generate **CSV report** from the portal |
| 8.2 | **Upload** report to **FMCSA** |
| 8.3 | **Compare** logs; validate **sequence ID**, **odometer**, and **vehicle miles** |

---

## Portal sync checkpoints

Verify portal sync **in parallel** during these phases:

- Phase 2 — Side menu and dashboard actions
- Phase 5 — ODND / PC pop-up logs
- Phase 6 — Bottom navigation and Self-Inspection edits

---

## How to share with your team

### Export diagram as image

1. Open [Mermaid Live Editor](https://mermaid.live)
2. Paste the **Detailed flow diagram** code block from this file
3. Export as **PNG** or **SVG**

### Export as PDF

- **VS Code / Cursor:** Install “Markdown PDF” extension → open this file → export to PDF
- **Or:** Paste into Google Docs / Notion → print or export PDF

### Edit diagram visually

- Open `docs/HOS-QA-Testing-Flow.drawio` in [diagrams.net](https://app.diagrams.net) (draw.io)

---

## Glossary

| Term | Meaning |
|------|---------|
| HOS | Hours of Service |
| ELD | Electronic Logging Device |
| DD | Duty status (Driving-related) |
| MF | Manual / form-related log (per your team definition) |
| ODND | On Duty Not Driving |
| PC | Personal Conveyance |
| DVIR | Driver Vehicle Inspection Report |
| FMCSA | Federal Motor Carrier Safety Administration |

---

*Document generated for QA team distribution.*
