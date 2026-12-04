# OKAPI - MySQL Vulnerability Risk Assessment

Assessment date: 2026-12-05

## Environment

- MySQL Community Server 8.4.13
- Official mysql:8.4 Docker image
- Gosu 1.19
- Go runtime 1.24.6
- Database process runs as UID 999
- No published database ports
- Running image matches latest pulled image

## Vulnerability findings

- Oracle Linux: 0 HIGH/CRITICAL
- Python dependencies: 9
- Gosu Go standard library: 26
- Total: 35
- Critical: 2
- High: 33

## Compensating controls

- No public database port
- Non-root database process
- Least privilege database accounts
- Separate migration account
- Remote root account locked
- Credential rotation completed
- Gosu used by container entrypoint

## Risk treatment

- Monitor upstream security updates.
- Validate individual vendor advisories.
- Reassess vulnerability applicability.
- Do not modify vendor packages in production.
- No vulnerability suppression.

Status: Open - preliminary assessment.
Production approval: Not granted.
