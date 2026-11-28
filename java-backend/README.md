# SandBox Skill Institute — Java enquiry backend

Spring Boot REST API that validates and stores website enquiries in MySQL. Java 17+, Spring Boot 3.4.5, Maven, MySQL 8+.

## Important Hostinger requirement
Hostinger's current support documentation says Java applications requiring a JVM are supported on Hostinger VPS, not standard Web/Cloud shared hosting. Keep the static HTML/CSS/JS website on its existing Hostinger Web Hosting plan if desired; run this API on a Hostinger VPS and connect it through an API subdomain such as `api.yourdomain.com`. This package does not assume your domain or database hostname.

## Endpoints
- `GET /api/health` — simple API health response.
- `POST /api/enquiries` — validate and save an enquiry; returns HTTP 201 and the generated enquiry ID.

Expected JSON: `name`, `phone`, `email`, `course`, `campus`, and optional `message`.

## Database setup
1. Create a MySQL database and a dedicated database user in Hostinger hPanel (or on the VPS).
2. Run `database/schema.sql` using phpMyAdmin or a MySQL client.
3. Note the exact MySQL hostname, database name, username and password from hPanel. Do not assume the hostname is `localhost`.
4. If MySQL is on shared hosting and the API runs on VPS, enable only the required remote database access/IP allowlist in hPanel if the plan supports it. Prefer a MySQL database on the VPS if remote access is unavailable.

## Build
Install Java 17+ and Maven, then from `java-backend/` run:

```bash
mvn clean package
```

JAR: `target/sandbox-backend-1.0.0.jar`

## Configure production environment
Set these environment variables on the VPS (example in `.env.example`):

- `DB_URL=jdbc:mysql://MYSQL_HOST:3306/sandbox_institute?useSSL=true&serverTimezone=Asia/Kolkata`
- `DB_USERNAME=...`
- `DB_PASSWORD=...`
- `CORS_ALLOWED_ORIGINS=https://yourdomain.com,https://www.yourdomain.com`
- `PORT=8080`

Never put real credentials in source code or commit them to Git. Hibernate uses `ddl-auto=validate`; create/update the table using the supplied SQL, not automatic schema mutation.

## VPS deployment outline
1. Provision a Hostinger VPS (Ubuntu recommended) and secure SSH access.
2. Install Java 17+ and Maven on the VPS, or build the JAR locally and upload it.
3. Create a restricted Linux service account named `sandboxapi`; create `/opt/sandbox-backend`.
4. Upload `target/sandbox-backend-1.0.0.jar` to `/opt/sandbox-backend/`.
5. Create `/etc/sandbox-backend.env` with the environment variables above; set owner root and permissions `600`.
6. Copy `deploy/sandbox-backend.service` to `/etc/systemd/system/`, then run `systemctl daemon-reload`, `systemctl enable --now sandbox-backend`, and `systemctl status sandbox-backend`. Adjust service memory if your VPS RAM is smaller/larger.
7. Configure Nginx using `deploy/nginx-api.conf.example`, proxying to `127.0.0.1:8080`.
8. Point `api.yourdomain.com` DNS A record to the VPS IP and issue an SSL certificate (for example, Certbot/Let's Encrypt). Do not expose port 8080 publicly; allow HTTPS 443 and SSH only as needed.
9. Test `https://api.yourdomain.com/api/health`.

## Connect the website
In `assets/js/main.js`, set `window.SANDBOX_API_BASE` before `main.js` loads, or replace `https://YOUR-API-DOMAIN` with the actual API origin. Example:

```html
<script>window.SANDBOX_API_BASE = "https://api.yourdomain.com";</script>
<script src="assets/js/main.js"></script>
```

CORS must contain the exact website origins (scheme + host, no path). Test a real enquiry and confirm the row appears in MySQL before launch.

## Security
- No public endpoint to list or delete enquiries.
- Request validation and server-side error messages.
- CORS allowlist.
- Use HTTPS, strong unique DB password, restricted DB user, backups, and rate limiting/CAPTCHA before public launch.
