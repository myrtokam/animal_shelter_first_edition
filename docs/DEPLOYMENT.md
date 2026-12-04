# Railway deployment (staging only)

1. Create a private GitHub repository and upload the contents of this folder, including Dockerfile. Do not upload .env.
2. In Railway create a project, add a MySQL service and an application service from your GitHub repository. The Dockerfile is used by Railway; users need no Docker.
3. Set application variables OCP_DB_URL=jdbc:mysql://<private mysql host>:3306/<database>, OCP_DB_USER, OCP_DB_PASSWORD using the MySQL service variables. Set OCP_ADMIN_EMAIL and a unique OCP_ADMIN_PASSWORD (12–72 UTF-8 bytes), OCP_SECURE_COOKIE=true. Keep OCP_REGISTRATION_ENABLED=false initially. Railway supplies PORT.
4. Generate a public domain for the application service only; do not expose MySQL publicly. Check logs for Flyway and application startup.
5. For controlled synthetic-data tests, temporarily set OCP_REGISTRATION_ENABLED=true. Register two organizations, create animals in each and verify isolation, then disable registration again.
6. Configure backups and test restore before any real data. Review hosting charges and data region.

This build has not been compiled or deployed in the authoring environment. Public registration lacks email verification and abuse prevention. Do not open it to unrestricted real-world use.
