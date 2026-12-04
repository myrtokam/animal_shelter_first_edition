# Release gates (not executed)
- Build with Maven and start against a clean MySQL database; verify Flyway migrations.
- Login with bootstrap admin; create animal and each clinical record; edit and archive; restart and verify persistence.
- Create viewer and clinician; verify forbidden writes and admin routes; deactivate and verify existing sessions cannot access data.
- Provision a second organization in test DB and verify cross-tenant IDs cannot be read, edited or referenced.
- Verify CSRF rejection, stale version conflict, malformed dates, SQL injection strings, XSS output encoding, and secure cookies behind TLS.
- Add login throttling, password recovery, clinical validation, audit coverage, dependency scanning, penetration test, backup restore, and review before production.
