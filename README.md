# Smart Complaint & Service Management System

A full-stack web application that helps users submit and track
complaints while allowing administrators to manage staff, assign
complaints, and monitor service progress.

## Overview

The **Smart Complaint & Service Management System** provides a
centralized workflow for handling service requests:

1.  A user registers and signs in.
2.  The user submits a complaint and tracks its status.
3.  An administrator views complaints and assigns them to staff.
4.  Staff members view assigned complaints and update their progress.
5.  Complaint history records status changes for tracking.

## Features

### User

-   Register and log in securely.
-   Submit complaints with a title, description, category, and priority.
-   View submitted complaints and their current status.
-   View complaint status history.

### Administrator

-   View complaint statistics.
-   View and monitor submitted complaints.
-   Add existing registered users as staff members.
-   Assign complaints to staff members.

### Staff

-   View assigned complaints.
-   Track assigned-work statistics.
-   Update complaint status, including progress and resolution.
-   Add remarks when updating a complaint, where supported by the
    application.

## Technology Stack

  Layer            Technologies
  ---------------- ------------------------------------
  Frontend         HTML, CSS, Bootstrap 5, JavaScript
  Backend          Java, Spring Boot
  Persistence      Spring Data JPA, Hibernate
  Database         MySQL
  Authentication   Spring Security, JWT
  Build tool       Maven

## Application Workflow

``` text
User registers / logs in
          |
          v
User submits a complaint
          |
          v
Administrator reviews complaint
          |
          v
Administrator assigns staff
          |
          v
Staff updates complaint status
          |
          v
User tracks complaint and history
```

Typical complaint status flow:

`SUBMITTED → ASSIGNED → IN_PROGRESS → RESOLVED`

Other statuses supported by the application may include `CLOSED` and
`REJECTED`.

## Project Structure

The project follows a standard Spring Boot Maven layout. The main
application code is under:

``` text
src/
└── main/
    ├── java/com/example/complaint_management/
    │   ├── config/
    │   ├── controller/
    │   ├── dto/
    │   ├── entity/
    │   ├── enums/
    │   ├── repository/
    │   └── service/
    └── resources/
        ├── application.properties
        └── static/
            ├── css/
            ├── js/
            ├── pages/
            └── index.html
```

The exact package contents may evolve as the project is developed.

## Prerequisites

Install the following before running the application locally:

-   JDK 21 or a compatible newer JDK.
-   MySQL Server.
-   Git.
-   A code editor such as Visual Studio Code.

The project includes the Maven Wrapper, so a separate Maven installation
is not required.

## Run Locally

### 1. Clone the repository

Replace `<your-github-username>` with your GitHub username.

``` bash
git clone https://github.com/<your-github-username>/smart-complaint-service-management-system.git
cd smart-complaint-service-management-system
```

If you use a different repository name, update the URL and folder name
accordingly.

### 2. Create the MySQL database

Log in to MySQL and run:

``` sql
CREATE DATABASE complaint_management_db;
```

### 3. Configure environment variables

Configure your local database credentials and JWT secret outside source
control.

For Windows PowerShell:

``` powershell
$env:DB_URL="jdbc:mysql://localhost:3306/complaint_management_db"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
$env:JWT_SECRET="replace_with_a_long_random_secret"
```

For macOS/Linux:

``` bash
export DB_URL="jdbc:mysql://localhost:3306/complaint_management_db"
export DB_USERNAME="root"
export DB_PASSWORD="your_mysql_password"
export JWT_SECRET="replace_with_a_long_random_secret"
```

Ensure `src/main/resources/application.properties` reads these
environment variables. For example:

``` properties
spring.application.name=complaint-management

spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/complaint_management_db}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

app.jwt.secret=${JWT_SECRET}
app.jwt.expiration=86400000
```

If your current configuration uses different property names, keep them
consistent with the environment variables you set. Never commit real
passwords, API keys, or JWT secrets.

### 4. Start the application

**Windows PowerShell:**

``` powershell
.\mvnw.cmd spring-boot:run
```

**macOS/Linux:**

``` bash
./mvnw spring-boot:run
```

### 5. Open the application

Visit:

``` text
http://localhost:8080/
```

The application serves its frontend pages from the Spring Boot static
resources.

## Main Pages

  -----------------------------------------------------------------------------------------
  Page                                Local URL
  ----------------------------------- -----------------------------------------------------
  Login                               `http://localhost:8080/`

  Registration                        `http://localhost:8080/pages/register.html`

  User Dashboard                      `http://localhost:8080/pages/user-dashboard.html`

  Admin Dashboard                     `http://localhost:8080/pages/admin-dashboard.html`

  Staff Dashboard                     `http://localhost:8080/pages/staff-dashboard.html`

  Staff Management                    `http://localhost:8080/pages/staff-management.html`
  -----------------------------------------------------------------------------------------

Dashboard access is controlled by the application's authentication and
authorization rules. Signing in with the appropriate role is required.

## Security Notes

-   Do not commit database passwords, JWT secrets, or other credentials.
-   Keep local environment files out of version control.
-   Use a strong, randomly generated JWT secret outside development.
-   Configure production database credentials and secrets through the
    deployment platform's environment-variable settings.
-   Review CORS, HTTPS, database access, and production security
    configuration before deploying publicly.

## Deployment

Deployment configuration is environment-specific. Before deploying,
prepare:

-   A hosted MySQL database.
-   Production environment variables for the database URL, username,
    password, and JWT secret.
-   A Java runtime compatible with the project.
-   A deployment service that can build and run the Spring Boot
    application.

Update this section with the live application URL and deployment
instructions once deployment is complete.

**Live Demo:** *Coming soon*

## Future Improvements

Potential enhancements include: - More detailed admin analytics and
reporting. - Search, filtering, and pagination for complaints. - Email
or in-app notifications. - More comprehensive automated tests. -
Production-grade logging and monitoring.

## Author

**Sudha Harini**

## License

No license has been specified yet. All rights are reserved unless a
license is added to this repository.
