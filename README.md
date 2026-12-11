# College ERP Management System

A beginner-friendly full-stack ERP starter built with React, Spring Boot, Spring Security HTTP Basic authentication, Spring Data JPA and MySQL.
website https://collegestudenterp.vercel.app/

## Features
- Login with Admin or Faculty demo account
- Dashboard summary
- Student CRUD
- Faculty CRUD
- Attendance CRUD
- Attendance percentage report
- MySQL persistence and REST APIs
- Role-based endpoint protection (ADMIN / FACULTY)

> This is a learning/demo starter. Before production use, replace HTTP Basic with HTTPS + token/session authentication, move credentials to environment variables, add validation, audit logs, backups and stronger authorization rules.

## Requirements
- JDK 25+
- Node.js 20+ and npm
- MySQL 8+
- Maven 3.9+ (or use the Maven wrapper if you add one)

## 1. Create the database
Run the SQL in `database/erp.sql` using MySQL Workbench or the MySQL command line.

## 2. Configure backend
Edit `backend/src/main/resources/application.properties` and set your MySQL username/password.

Example:
`spring.datasource.username=root`
`spring.datasource.password=YOUR_MYSQL_PASSWORD`

Open a terminal in `backend` and run:
```bash
mvn spring-boot:run
```
Backend: http://localhost:8080

## 3. Run frontend
Open another terminal in `frontend`:
```bash
npm install
npm run dev
```
Frontend: http://localhost:5173

## Demo login
- Admin: `admin` / `admin123`
- Faculty: `faculty` / `faculty123`

The browser sends HTTP Basic credentials to the backend after login. This is for local learning only; use HTTPS and a stronger authentication design in a deployed system.

## REST API
All endpoints require authentication.

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/dashboard` | Dashboard totals |
| GET/POST | `/api/students` | List/create students |
| GET/PUT/DELETE | `/api/students/{id}` | Read/update/delete student |
| GET/POST | `/api/faculty` | List/create faculty |
| GET/PUT/DELETE | `/api/faculty/{id}` | Read/update/delete faculty |
| GET/POST | `/api/attendance` | List/create attendance |
| GET/PUT/DELETE | `/api/attendance/{id}` | Read/update/delete attendance |
| GET | `/api/attendance/report` | Attendance percentage by student |

Admin can create, update and delete records. Faculty can view records and mark attendance. The sample configuration keeps student/faculty master-data changes admin-only.

## Project structure
- `frontend/`: React UI and Axios API client
- `backend/`: Spring Boot REST API, entities, repositories, services and security
- `database/`: SQL database creation script

## Important project explanation
React renders the user interface. Axios sends HTTP requests to Spring Boot REST controllers. The service layer contains business logic. Spring Data JPA communicates with MySQL. Spring Security checks the logged-in user's role before allowing protected operations.

## Container deployment

```bash
docker compose up --build
```

Services:
- Frontend: http://localhost:5173
- Backend: http://localhost:8080
- MySQL: localhost:3306

Set `MYSQL_ROOT_PASSWORD` before deploying outside local development:

```bash
MYSQL_ROOT_PASSWORD=change-me docker compose up --build
```

For Azure deployment, install Azure CLI and AZD, then authenticate and provision the planned App Service and MySQL resources.

## Deploy frontend to Vercel

The repository includes `vercel.json` for Vite frontend deployment.

1. In Vercel, import `https://github.com/chinnasamyramesh8524/ERP.git`.
2. Set `VITE_API_BASE_URL` to the public URL of the Spring Boot backend, ending in `/api`.
3. Deploy. The frontend can be hosted by Vercel while the Java backend and MySQL database must run on another host.

Example:
```text
VITE_API_BASE_URL=https://your-backend.example.com/api
```
