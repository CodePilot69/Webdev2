# WEBDEV2 Week 18 — Final Test & Verification Report

**Student:** IRA PALABAY (`2510994`)  
**Tested Branch:** `finals` (`b177738` base `week17`)  
**Environment:** JDK 17, Apache Maven (`.\mvnw.cmd clean verify`), MySQL 8.0.46 (`127.0.0.1:3307`)

---

## 1. Automated Test Suite on `finals` Branch

Command executed against disposable `vetclinic_finals_test` on MySQL 8.0.46:
```powershell
$env:DB_URL = "jdbc:mysql://127.0.0.1:3307/vetclinic_finals_test?useSSL=false&allowPublicKeyRetrieval=true"
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = ""
.\mvnw.cmd clean verify
```

**Result:** `BUILD SUCCESS` — **`Tests run: 27, Failures: 0, Errors: 0, Skipped: 0`** (Full log saved in [`evidence/finals_verify_summary.txt`](evidence/finals_verify_summary.txt)).

| Test Class | Scope | Executed | Failures | Errors | Skipped |
|---|---|---|---|---|---|
| `AppointmentApiIntegrationTests` | REST CRUD, Validation `400`, `404`, `409`, Pagination cap | 6 | 0 | 0 | 0 |
| `SecurityIntegrationTests` | `/api/health`, BCrypt, 8 RBAC + CSRF + Logout scenarios | 3 | 0 | 0 | 0 |
| `ServiceBusinessRuleUnitTests` | Mockito business guards (`409`, page size cap) | 4 | 0 | 0 | 0 |
| `MySqlTransactionIntegrationTests` | Non-`@Transactional` proxy commit & duplicate rollback | 2 | 0 | 0 | 0 |
| `RelationshipAndCapstoneTests` | 1:1, 1:N, `Enrollment`, lazy/fetch-join, `orphanRemoval` | 5 | 0 | 0 | 0 |
| `PetIntegrationTests` | CRUD queries & `@Transactional` batch rollback | 3 | 0 | 0 | 0 |
| `TasktrackerApplicationTests` | Spring context, MVC views & smoke checks | 4 | 0 | 0 | 0 |
| **Total** | | **27** | **0** | **0** | **0** |

---

## 2. Cumulative Functional & Release Verification
- **Browser UAT (`docs/week16/test_matrix.md`):** `8/8` cases (`UAT-01`..`UAT-08`) executed on `http://localhost:8080/index.html` covering manager CRUD, `400`/`404`/`409`, atomic booking reload persistence, `clinic_reader` RBAC isolation, `375x812` responsive check (`DEF-01`), and clean logout/re-login (`DEF-02`).
- **Packaged Release Rehearsal (`docs/week17/uat.md`, [`docs/week17/evidence/release_rehearsal.txt`](../week17/evidence/release_rehearsal.txt)):** `6/6` live scenarios executed against `target/tasktracker-0.0.1-SNAPSHOT.jar` (`59646743` bytes) running with `--spring.profiles.active=release` (`ddl-auto=validate`, `app.seed.enabled=false`) under restricted MySQL user `vetclinic_app@localhost`, including JAR stop/restart persistence verification.

---

## 3. Remaining Limitations & Pending Actions
1. **Unlisted Video Walkthrough:** Narration recording, YouTube unlisted upload, and signed-out playback check must be completed by the student using [`walkthrough_script.md`](walkthrough_script.md) before Moodle submission.
2. **Local HTTP Session Cookie:** `COOKIE_SECURE=false` is enabled for `localhost` testing; production HTTPS deployment must export `COOKIE_SECURE=true`.
