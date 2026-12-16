<div align="center">

# Smart Complaint & Service Management System

A role-based complaint management platform that helps users raise service complaints, administrators manage staff and assignments, and staff track complaints through resolution.

[![Live Demo](https://img.shields.io/badge/Live-Demo-brightgreen?style=for-the-badge)](https://smart-complaint-service-management-system.onrender.com/)
[![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/Database-MySQL%20%2F%20TiDB-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)

**[Open Live Application](https://smart-complaint-service-management-system.onrender.com/)**

</div>

---

## Overview

The **Smart Complaint & Service Management System** is a full-stack web application designed to streamline complaint handling. It provides separate experiences for users, administrators, and staff members, with secure authentication and a complaint-status workflow.

Users can submit and track complaints. Administrators can view complaints, manage staff, and assign work. Staff members can view their assigned complaints and update their progress.

## Screenshots

> The images below are loaded from the `screenshots/` folder in this repository. Keep the filenames the same, or update the paths here to match your actual image filenames.

### Login
![Login page](screenshots/login.png)

### Registration
![Registration page](screenshots/register.png)

### User Dashboard
![User dashboard](screenshots/user-dashboard.png)

### Admin Dashboard
![Admin dashboard](screenshots/admin-dashboard.png)

### Staff Dashboard
![Staff dashboard](screenshots/staff-dashboard.png)

### Complaint History
![Complaint history](screenshots/complaint-history.png)

## Live Demo

**Live application:** https://smart-complaint-service-management-system.onrender.com/

The application is deployed on Render. As it uses a free web-service instance, it may take a little time to respond after a period of inactivity.

## Features

### User
- Register and log in securely.
- Submit new service complaints.
- View submitted complaints and their current status.
- Review complaint status history.

### Administrator
- Access the administrator dashboard.
- View and manage submitted complaints.
- Add and view staff members.
- Assign complaints to staff members.
- Monitor complaint progress.

### Staff
- Access the staff dashboard.
- View complaints assigned to them.
- Update complaint status as work progresses.

### Security and workflow
- JWT-based authentication.
- Role-based access for `USER`, `STAFF`, and `ADMIN`.
- Passwords handled through Spring Security.
- Complaint workflow: `SUBMITTED` → `ASSIGNED` → `IN_PROGRESS` → `RESOLVED`.
- Additional supported statuses: `CLOSED`, `REJECTED`.

## Technology Stack

| Layer | Technologies |
|---|---|
| Frontend | HTML5, CSS3, JavaScript, Bootstrap |
| Backend | Java, Spring Boot |
| Security | Spring Security, JWT |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL-compatible database (TiDB Cloud used for deployment) |
| Build tool | Maven |
| Deployment | Render (Docker) |

## Application Architecture

```text
Browser
   |
   | HTML / CSS / Bootstrap / JavaScript
   v
Spring Boot Application
   |
   | REST API + JWT Authentication
   v
Spring Security
   |
   | Spring Data JPA / Hibernate
   v
MySQL-compatible Database (MySQL / TiDB)
```

## Main API Endpoints

All protected endpoints require a valid JWT bearer token, except registration and login.

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/register` | Register a user |
| POST | `/api/auth/login` | Authenticate and obtain a token |
| POST | `/api/complaints/submit` | Submit a complaint |
| GET | `/api/complaints/my` | Get the logged-in user's complaints |
| GET | `/api/complaints` | View complaints (admin) |
| GET | `/api/complaints/{complaintId}` | Get complaint details |
| POST | `/api/assignments/assign/{complaintId}` | Assign a complaint to staff |
| GET | `/api/assignments/my` | Get the logged-in staff member's assignments |
| PUT | `/api/workflow/status/{complaintId}` | Update complaint status |
| GET | `/api/workflow/history/{complaintId}` | View complaint status history |
| POST | `/api/staff` | Add a staff member |
| GET | `/api/staff` | View staff members |

## Run Locally

### Prerequisites

- Java JDK 21 or later
- Git
- MySQL 8 or a compatible MySQL-protocol database
- An IDE such as Visual Studio Code or IntelliJ IDEA (optional)

### 1. Clone the repository

```bash
git clone https://github.com/SudhaHarini05/smart-complaint-service-management-system.git
cd smart-complaint-service-management-system
```

### 2. Create the database

Create a database in MySQL:

```sql
CREATE DATABASE complaint_management_db;
```

The application uses Hibernate schema updates (`spring.jpa.hibernate.ddl-auto=update`) to create/update the required tables when it starts.

### 3. Configure environment variables

Set these environment variables before starting the application. Use your own database username, password, and a strong JWT secret. Do not commit credentials or secrets to GitHub.

**Windows PowerShell example:**

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/complaint_management_db"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
$env:JWT_SECRET="replace_with_a_long_random_secret"
```

For a cloud MySQL-compatible database, use the connection URL and TLS settings supplied by that database provider.

### 4. Start the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

Open the application at:

```text
http://localhost:8080
```

## Database Notes

The application uses a MySQL-compatible database. The deployed version uses TiDB Cloud through its MySQL-compatible connection interface. For local development, a local MySQL database can be used.

The application creates and updates its tables through Hibernate. For production deployments, configure database credentials and the JWT secret as environment variables in the hosting platform rather than hardcoding them in source files.

## Deployment

The application is containerized with a `Dockerfile` and deployed as a Render Web Service. The deployed service reads its database connection details and JWT secret from environment variables.

- **Hosting:** Render
- **Database:** TiDB Cloud Starter
- **Container:** Docker
- **Application port:** Uses the `PORT` environment variable when provided by the hosting platform.

Free hosting services and database tiers have usage limits and availability constraints. Check the provider dashboards for current limits.

## Repository Structure

```text
complaint-management/
├── screenshots/
├── src/
│   └── main/
│       ├── java/
│       └── resources/
├── .gitignore
├── Dockerfile
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

*The exact package and resource subfolders are omitted here for readability.*

## Future Enhancements

- Email notifications for complaint assignment and status changes.
- Complaint search, filtering, and pagination.
- File and image attachments for complaints.
- Dashboard analytics and downloadable reports.
- Automated tests and expanded validation.

## Author

**Sudha Harini**  
B.Tech — Computer Science and Engineering

---

<div align="center">

© 2026 Smart Complaint & Service Management System. Built By Sudha Harini.

</div>
