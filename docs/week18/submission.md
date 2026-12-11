# WEBDEV2 Week 18 — Final Examination Submission Index

**Student:** IRA PALABAY (Student ID: `2510994`, BSIT-II)  
**Repository:** `https://github.com/CodePilot69/Webdev2.git`  

**Application Entry Point:** Spring Boot REST API + Vanilla HTML/CSS/JS Frontend (`src/main/resources/static/index.html`)  
**Release Artifact Command:** `java -jar target/tasktracker-0.0.1-SNAPSHOT.jar --spring.profiles.active=release`

---

## 1. Contributor Declaration
- **Sole Contributor:** **IRA PALABAY** (`iramishael.palabay@lorma.edu`) designed, implemented, tested, debugged, packaged, and documented the entire Vet Clinic Capstone application (Spring Boot backend, MySQL DDL/seed/view/access scripts, vanilla JS frontend, and 27 automated tests).

---

## 2. Final Examination Document Index
- **Setup & Release Startup Guide:** [`docs/week17/setup.md`](../week17/setup.md)
- **REST API Contract Documentation:** [`API.md`](../../API.md)
- **End-User Guide:** [`docs/week17/user_guide.md`](../week17/user_guide.md)
- **Individual Architecture, Security & Transaction Defense:** [`docs/week18/lecture.md`](lecture.md)
- **Final Verification & Release Test Report:** [`docs/week18/test_report.md`](test_report.md) ([`evidence/finals_verify_summary.txt`](evidence/finals_verify_summary.txt))
- **Ongoing Assessment 6 — Release-Readiness Audit:** [`docs/week18/readiness.md`](readiness.md)
- **Step-by-Step Recording Script (No Secrets Shown):** [`docs/week18/walkthrough_script.md`](walkthrough_script.md)

---


- **Required Chapter Index Template (match timestamps after recording [`walkthrough_script.md`](walkthrough_script.md)):**
  - `00:00` — Project & Release Identity (Repo, `finals` branch, local MySQL + Spring Boot topology)
  - `[MM:SS]` — Architecture & Request Trace (Vanilla JS → Controller/DTO → Service → Repository/JPA → MySQL)
  - `[MM:SS]` — Authenticated Browser Workflow (`clinic_manager` CRUD for Appointments & Owners, filters/pagination, reload persistence)
  - `[MM:SS]` — Negative & Security Cases (`400`, `404`, `409`, anonymous `401`, `clinic_reader` `403`, missing CSRF `403`, logout invalidation)
  - `[MM:SS]` — Business Integrity (`POST /api/appointments/book` commit + duplicate conflict MySQL rollback)
  - `[MM:SS]` — Testing, Defects & Clean Release (`.\mvnw.cmd clean verify` `27/27`, `DEF-01`/`DEF-02`, `--spring.profiles.active=release` + restart persistence)
  - `[MM:SS]` — Individual Defense (Contributions, session+CSRF vs. JWT tradeoff, root-cause diagnosis, honest limitations)
