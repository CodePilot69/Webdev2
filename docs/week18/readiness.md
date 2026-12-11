# Ongoing Assessment 6 — Release-Readiness Audit (`finals`)

**Student:** IRA PALABAY (`2510994`)  
**Course:** WEBDEV2 (Week 18 Final Examination Administrative Audit)  
**Target Repository:** `https://github.com/CodePilot69/Webdev2.git`  


---

## 1. Lecture Readiness Audit

### A. Requirement-to-Document & Walkthrough Chapter Map
| Final Scope Requirement | Code / SQL Location | Documentation Evidence | Walkthrough Chapter |
|---|---|---|---|
| Vanilla JS Frontend + UI States | `src/main/resources/static/index.html`, `app.js`, `styles.css` | [`docs/week16/test_matrix.md`](../week16/test_matrix.md) (`UAT-01`..`UAT-08`) | Chapter 3 |
| Two-Resource Persisted CRUD + DTOs + Validation + Errors | `AppointmentController`, `OwnerController`, `GlobalExceptionHandler` | [`API.md`](../../API.md), [`docs/week18/lecture.md`](lecture.md) §1 | Chapters 2–4 |
| Pagination, Sorting & Status Filtering (`size <= 100`) | `AppointmentService.findAll()`, `AppointmentRepository` | [`API.md`](../../API.md) §1, [`docs/week17/uat.md`](../week17/uat.md) (`REL-05`) | Chapter 3 |
| Joined Report / View + Related Tables (`3+`) | `src/main/resources/db/schema.sql`, `views.sql` (`v_appointment_summary`) | [`docs/week17/setup.md`](../week17/setup.md) §2, [`docs/week17/uat.md`](../week17/uat.md) (`REL-03`) | Chapters 1 & 5 |
| Atomic Workflow + Post-Write Rollback | `AppointmentService.bookAppointmentAtomic()`, `VeterinarianRepository.findByIdForUpdate()` | [`docs/week18/lecture.md`](lecture.md) §3, `MySqlTransactionIntegrationTests` | Chapter 5 |
| Security (BCrypt, Roles, Session + CSRF, Restricted DB User) | `SecurityConfig.java`, `AuthController.java`, `access_control.sql` | [`docs/week18/lecture.md`](lecture.md) §2, `SecurityIntegrationTests` | Chapter 4 |
| Executed Tests, Defects & Packaged Release Rehearsal | `src/test/java/com/example/tasktracker/*`, `application-release.properties` | [`docs/week18/test_report.md`](test_report.md), [`docs/week17/uat.md`](../week17/uat.md) | Chapters 6 & 7 |

### B. Individual Ownership & Honest Known-Limitations Declaration
- **Individual Ownership:** `100%` sole author — Ira Palabay (`3102379`). No external group teammates.
- **Honest Known Limitations:**
  - Local setup runs over HTTP (`COOKIE_SECURE=false`); HTTPS requires `COOKIE_SECURE=true`.
  - Unlisted YouTube walkthrough recording has not yet been recorded/uploaded by the student (`PENDING_USER_UPLOAD` in [`submission.md`](submission.md)).

---

## 2. Laboratory Readiness Audit

| Audit Item | Verification Status | Details / Location |
|---|---|---|
| Source code & tests present on `finals` branch | VERIFIED | Branched cleanly from `week17`; `27/27` Maven tests pass via `.\mvnw.cmd clean verify` ([`evidence/finals_verify_summary.txt`](evidence/finals_verify_summary.txt)) |
| Config examples & SQL setup scripts sanitized | VERIFIED | [`application.properties.example`](../../application.properties.example) and [`access_control.sql`](../../src/main/resources/db/access_control.sql) contain placeholders (`CHANGE_ME_*`), zero committed DB/user passwords or `JSESSIONID` cookies |
| Documentation & User/Setup guides accessible | VERIFIED | [`submission.md`](submission.md), [`lecture.md`](lecture.md), [`test_report.md`](test_report.md), [`setup.md`](../week17/setup.md), [`user_guide.md`](../week17/user_guide.md), [`API.md`](../../API.md) |
| GitHub repository `finals` branch push & permission check | VERIFIED | Pushed to `https://github.com/andreikurtchuhap-debug/WEBDEV2/tree/finals` |
| Unlisted YouTube video signed-out playback & audio/readability | PENDING USER | Student must record [`walkthrough_script.md`](walkthrough_script.md), upload as Unlisted, verify playback in an incognito/signed-out window, and paste URL into [`submission.md`](submission.md) before Moodle submission |
