# OCP Java healthcare platform — 0.3.0 candidate
Java 21 / Spring Boot / MySQL 8.4 / Flyway / JDBC / HTML CSS JS. This is an unverified build candidate, not a production release. The previous Python pilot is not required. Legacy source and schema are reference only; no automatic migration of legacy data.

## Local startup
Install Docker with Compose. Copy `.env.example` to `.env`, set distinct strong database and admin passwords (admin 12–72 UTF-8 bytes), and email. Run `docker compose up --build` and visit http://localhost:8080. For local HTTP only use OCP_SECURE_COOKIE=false. For hosting use HTTPS reverse proxy and set it true. Keep MySQL private, back up its volume, and never commit `.env`. The app port binds to loopback in Compose. Hosting has not been tested.

## Architecture
Separate relational tables per clinical module, shared JDBC repository and service, typed dates and animal foreign keys, tenant-scoped reads and writes, optimistic version checks, archive, BCrypt, Spring Security session and CSRF, audit events. The UI is shared across modules. Organization provisioning is bootstrap-only; user administration is scoped to the current organization. No separate Java model per clinical entity yet; generic DTO and shared service are used. Medication references are text, not foreign keys. Clinical workflows, attachments, MFA, login throttling, password recovery, full audit coverage, backup/restore validation, TLS proxy configuration and independent security testing remain open. No real patient/owner data until verified.

## Verification
Run `mvn test`, `docker compose up --build`, then execute the checklist in docs/verification.md. Maven dependencies and Docker were unavailable in the authoring environment, so no successful Java build or MySQL integration is claimed.


## Community staging update
Adds organization registration (disabled by default), organization type and workspace identity. See [deployment guide](docs/DEPLOYMENT.md). Original Java models and DAOs remain in legacy and are NOT integrated into the active backend. No production readiness claim.
