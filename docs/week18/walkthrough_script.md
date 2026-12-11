# WEBDEV2 Week 18 — Recorded Walkthrough Script (No Secrets Shown)

Follow this sequence while screen-recording so your unlisted YouTube video covers 100% of the Week 18 rubric without revealing any secrets, DB passwords, or session cookies.

### Pre-Recording Checklist
1. Export environment variables in your terminal **off-camera** (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `APP_SEED_MANAGER_PASSWORD`, `APP_SEED_READER_PASSWORD`) — never show password strings on screen or paste them into terminal history during recording.
2. Start MySQL (`3306` or `3307`) and boot the packaged release JAR:
   ```powershell
   java -jar target\tasktracker-0.0.1-SNAPSHOT.jar --spring.profiles.active=release
   ```
3. Open `http://localhost:8080/index.html` in Chrome with **DevTools → Network** open.

---

### Chapter-by-Chapter Recording Sequence

1. **Chapter 1 — Project & Release Identity (`00:00`)**
   - State your name (*IRA PALABAY***, `2510994`), repository (`https://github.com/CodePilot69/Webdev2.git`), submitted branch (`finals`), and problem domain (Vet Clinic Appointment & Owner Management Portal).
   - Show [`docs/week17/setup.md`](../week17/setup.md), [`application-release.properties`](../../src/main/resources/application-release.properties), and mention MySQL + `vetclinic_app` least-privilege user.

2. **Chapter 2 — Architecture & Request Trace**
   - Trace one `GET /api/appointments` request from `app.js` `request()` → `AppointmentController` → `AppointmentService` → `AppointmentRepository` → MySQL → `AppointmentResponseDTO` → DOM `.textContent` rendering.
   - Show [`GlobalExceptionHandler.java`](../../src/main/java/com/example/tasktracker/exception/GlobalExceptionHandler.java) and [`API.md`](../../API.md).

3. **Chapter 3 — Authenticated Browser Workflow**
   - Log in as `clinic_manager` (mention role without typing visible password if masked).
   - Demonstrate **List + Filter (`status=SCHEDULED`) + Pagination + Detail lookup**, then **Create** an Owner (`POST /api/owners`) and an Appointment (`POST /api/appointments`), **Patch** an Appointment status (`PATCH`), **Reload the browser** to prove MySQL persistence, and **Delete** the test Appointment (`DELETE 204`).

4. **Chapter 4 — Negative & Security Cases**
   - In browser: submit invalid form (`400` field errors), lookup `99999` (`404`), attempt deleting Owner `#1` who still owns pets (`409 Conflict`).
   - Sign out, verify read/write blocked when anonymous (`401`), log in as `clinic_reader` (show manager buttons hidden), then show **direct curl/API checks** proving `POST /api/appointments` returns `403` for `clinic_reader` and `403` when `X-CSRF-TOKEN` is omitted.
   - Log out again and confirm `GET /api/appointments` returns `401`.

5. **Chapter 5 — Business Integrity (Commit & Rollback)**
   - Run an atomic booking (`POST /api/appointments/book`) for `Buddy` + `Dr. Elena Ramos` and show vet `available_slots` decrement (`5 → 4`) and pet `visit_count` increment (`0 → 1`) in MySQL (`SELECT ... FROM veterinarians; SELECT ... FROM v_appointment_summary;`).
   - Retry the exact same `(petId, appointmentDate)` to trigger `409 Conflict` on `uk_pet_appointment_date`, then re-query MySQL to prove zero partial changes remained and explain `LockModeType.PESSIMISTIC_WRITE` + `@Transactional` rollback.

6. **Chapter 6 — Testing, Defects & Packaged Release**
   - Run `.\mvnw.cmd clean verify` showing **`27/27` tests passing** and briefly explain `DEF-01` (`styles.css`) and `DEF-02` (`app.js`).
   - Show `GET http://localhost:8080/api/health` returning `{"status":"UP","database":"UP"}`, stop/restart the JAR, and refresh `http://localhost:8080/index.html` to prove persistence across restarts.

7. **Chapter 7 — Individual Defense**
   - Summarize your sole contribution, one design tradeoff (server session + CSRF vs. JWT in `localStorage`), one root-cause diagnosis (`DEF-01` or `DEF-02`), and honest limitations (`COOKIE_SECURE=false` over local HTTP).

---

### Post-Recording Verification
- Upload to YouTube as **Unlisted**.
- Open the video in an **Incognito / signed-out window** to verify playback, crisp code readability, and clear audio.
- Add real `[MM:SS]` timestamps and your YouTube URL to [`submission.md`](submission.md) before pasting the GitHub `finals` link and YouTube URL into Moodle.
