# Complaint Portal

College complaint management system built with Spring Boot, Thymeleaf and Spring Data JPA.

## Features

**Student** – register, log in (any password), submit complaints, track status and admin remarks,
withdraw a complaint while it is still pending.

**Admin** – register with the master password, see dashboard statistics, view every complaint,
change status / write remarks, delete complaints, view all users and delete users
(their complaints are removed with them).

## Run locally

Requires JDK 17+ and Maven.

```bash
mvn spring-boot:run
```

Open http://localhost:8080. Without any configuration the app uses a local H2 file database in `./data`.
All tables are created automatically on first start.

## Configuration

Everything is set through environment variables:

| Variable                | Purpose                                              | Default                        |
|-------------------------|------------------------------------------------------|--------------------------------|
| `DB_URL`                | JDBC URL of MySQL / PostgreSQL                       | local H2 file (`./data`)       |
| `DB_USERNAME`           | Database user                                        | `sa`                           |
| `DB_PASSWORD`           | Database password                                    | empty                          |
| `ADMIN_MASTER_PASSWORD` | Password needed to register an admin                 | `admin@123`                    |
| `COOKIE_SECURE`         | Set to `true` when served over HTTPS                 | `false`                        |
| `APP_TIMEZONE`          | Time zone used for complaint dates                   | `Asia/Kolkata`                 |
| `PORT`                  | HTTP port                                            | `8080`                         |

Examples for `DB_URL`:

```
jdbc:mysql://localhost:3306/complaint_portal
jdbc:postgresql://localhost:5432/complaint_portal
```

The database itself must exist; the application creates and updates the tables.

## Deploy

**Docker with MySQL (local or any VPS):**

```bash
docker compose up --build
```

**Any cloud host (Render, Railway, Fly.io, ...):** build with the included `Dockerfile`, create a managed
MySQL or PostgreSQL database, and set `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `ADMIN_MASTER_PASSWORD`
and `COOKIE_SECURE=true`. Do not rely on the H2 file database in the cloud, because most hosts reset
the disk on every deploy.

Before going live, change the master password and the database passwords from the defaults.

## Structure

```
src/main/java/com/complaintportal
├── config        Security (CSRF, password hashing) and MVC config
├── controller    Home, Auth, Student, Admin
├── dto           Form objects and dashboard counts
├── model         JPA entities and enums
├── repository    Spring Data repositories
├── security      Session user and role-based access interceptor
├── service       Auth, complaint and user logic
└── web           Template helpers (current user, form errors, flash messages)
src/main/resources
├── templates     Thymeleaf pages (fragments/, student/, admin/)
└── static        css/ and js/
```
