# WEBDEV2 Week 18 — Individual Architecture, Security & Transaction Defense

**Student:** IRA PALABAY (`2510994`)  
**Branch:** `finals`

---

## 1. Full-Stack Architecture & End-to-End Request Trace
The application strictly separates presentation, HTTP contract, business rules, persistence, and storage:
1. **Vanilla Frontend (`src/main/resources/static/index.html`, `app.js`, `styles.css`):**
   - Served under the same origin (`http://localhost:8080`) using semantic HTML forms, CSS Grid/responsive styling, and modular `request(path, options)` fetch helpers handling `204 No Content`, structured JSON `ErrorResponse`, and network failures.
   - All user-originated fields render via DOM `.textContent` rather than raw HTML interpolation to prevent DOM XSS.
2. **REST Controller & DTO Boundary (`controller/AppointmentController.java`, `controller/OwnerController.java`):**
   - Accepts validated request DTOs (`CreateAppointmentRequest`, `UpdateAppointmentRequest`, `CreateOwnerRequest`) decorated with `@Valid`.
   - Zero JPA entity classes cross controller boundaries; responses emit `AppointmentResponseDTO`, `OwnerResponseDTO`, `VetResponseDTO`, `Page<AppointmentResponseDTO>`, or `ErrorResponse`.
3. **Service & Validation Layer (`service/AppointmentService.java`, `service/OwnerService.java`, `exception/GlobalExceptionHandler.java`):**
   - Enforces business invariants, caps pagination (`MAX_PAGE_SIZE = 100`), normalizes status defaults, and maps entities to DTOs inside `@Transactional` / `@Transactional(readOnly = true)` boundaries while `spring.jpa.open-in-view=false` prevents lazy-loading leaks.
   - `GlobalExceptionHandler` converts `MethodArgumentNotValidException` → `400`, `ResourceNotFoundException` → `404`, `DuplicateAppointmentException` / `DataIntegrityViolationException` → `409`, and unexpected exceptions → safe generic `500` without leaking stack traces.
4. **Repository & MySQL Storage (`repository/*`, `src/main/resources/db/schema.sql`, `views.sql`):**
   - Relational MySQL tables (`owners` → `pet` → `appointments` ← `veterinarians`, plus `app_users`, `user_profiles`, and academic exercise tables `departments`/`employees`/`students`/`courses`/`enrollment`), queried via derived methods, `JOIN FETCH` queries (`AppointmentRepository.findByIdWithDetails`), and the reporting view `v_appointment_summary`.

---

## 2. Authentication, Authorization & Session Security Rationale
- **Adaptive Password Hashing (`SecurityConfig.java`, `ClinicUserDetailsService.java`):** Passwords in `app_users.password_hash` are stored exclusively as `BCryptPasswordEncoder` hashes and never returned in DTOs or logs.
- **Role Matrix (`SecurityFilterChain` + `@EnableMethodSecurity`):**
  - Public: `/`, `/index.html`, `/styles.css`, `/app.js`, `GET /api/health`, `GET /api/auth/csrf`, `POST /api/auth/login`, `POST /api/auth/logout`.
  - `ROLE_READER` & `ROLE_MANAGER`: authenticated `GET /api/**`.
  - `ROLE_MANAGER` only: `POST`, `PUT`, `PATCH`, `DELETE` on `/api/**` enforced at both HTTP URL matchers and service `@PreAuthorize("hasRole('MANAGER')")`.
- **Session + CSRF Choice vs. Stateless JWT:** Server-side `HttpSessionSecurityContextRepository` (`HttpOnly`, `SameSite=Lax` cookie `JSESSIONID`) paired with `HttpSessionCsrfTokenRepository` (`X-CSRF-TOKEN` rotated on login/logout) avoids exposing bearer tokens in `localStorage` to XSS while preserving reliable session invalidation on logout. Unauthenticated API access returns `401` JSON rather than an HTML login redirect (`302`), and missing CSRF or insufficient roles return `403` JSON.
- **Least-Privilege DB Identity:** Runtime release execution connects as `vetclinic_app@localhost` granted only `SELECT, INSERT, UPDATE, DELETE` (`access_control.sql`), preventing schema drops (`DROP`/`ALTER`) from the app tier.

---

## 3. Business Rules, Transaction Boundary & Concurrency Control
`AppointmentService.bookAppointmentAtomic(CreateAppointmentRequest)` executes three database mutations inside one `@Transactional` boundary:
1. Acquires a row lock on the target veterinarian via `VeterinarianRepository.findByIdForUpdate(vetId)` (`@Lock(LockModeType.PESSIMISTIC_WRITE)` → `SELECT ... FOR UPDATE`), preventing concurrent transactions from overbooking `available_slots`.
2. Decrements `veterinarian.available_slots` and flushes (`saveAndFlush`).
3. Increments `pet.visit_count` and flushes (`saveAndFlush`).
4. Saves the `Appointment` row via `saveAndFlush`. If `(pet_id, appointment_date)` violates `uk_pet_appointment_date`, Spring throws `DataIntegrityViolationException`, rolling back the entire MySQL transaction so writes #1 and #2 never commit partially (`MySqlTransactionIntegrationTests` proves both parent tables retain pre-transaction values).
- **Delete Integrity:** `OwnerService.delete(id)` explicitly checks `petRepository.existsByOwnerId(id)` and throws `DataIntegrityViolationException` (`409 Conflict`) rather than silently cascading deletions across historical clinic pets.

---

## 4. Testing Strategy, Diagnosis & Design Tradeoffs
- **Layered Coverage:** Service rule unit tests (`ServiceBusinessRuleUnitTests`, Mockito) isolate boundary guards quickly; MockMvc security & API integration tests (`SecurityIntegrationTests`, `AppointmentApiIntegrationTests`) verify full Spring Security filter chain + CSRF + JSON shapes; non-`@Transactional` integration tests (`MySqlTransactionIntegrationTests`) prove real MySQL commit/rollback across proxy boundaries without false-positive test transaction rollbacks.
- **Root-Cause Repairs Documented in `docs/week16/defects.md`:**
  - `DEF-01`: Fixed mobile (`375x812`) CSS Grid horizontal overflow by setting `min-width: 0; max-width: 100%;` on grid items (`styles.css`) rather than stripping table columns.
  - `DEF-02`: Fixed stale error banners persisting across Sign Out / Sign In by resetting DOM status containers and hiding `#detail-panel` inside `handleLogout()` (`app.js`).
- **Tradeoff — Explicit DTO Classes vs. Record/MapStruct Automation:** Writing explicit request/response DTO classes added minor boilerplate, but gave strict control over null-field semantics for `PUT` vs. partial `PATCH` and guaranteed Hibernate proxy isolation with `open-in-view=false`.
- **Known Limitations:** Session cookies use `COOKIE_SECURE=false` over local `http://localhost:8080` and require `COOKIE_SECURE=true` behind TLS in production; CSRF `X-CSRF-TOKEN` must be re-fetched after login/logout; standalone browser UAT must be recorded and uploaded by the student to satisfy the unlisted video requirement.
