# Employee Management System Portal

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-brightgreen?style=for-the-badge&logo=springboot&logoColor=white)
![Next.js](https://img.shields.io/badge/Next.js-14-black?style=for-the-badge&logo=next.js&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Latest-blue?style=for-the-badge&logo=postgresql&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)

Built a monolithic Employee Management System using Spring Boot, providing REST APIs to manage employees, departments, and locations.

---

## Table of Contents

- [Employee Management System Portal](#employee-management-system-portal)
  - [Table of Contents](#table-of-contents)
  - [Project Description](#project-description)
  - [Project Folder Structure](#project-folder-structure)
  - [Tech Stack](#tech-stack)
    - [Backend](#backend)
    - [Frontend](#frontend)
    - [Under Progression](#under-progression)
  - [](#)
  - [Features](#features)
    - [Employee Management](#employee-management)
    - [Department Management](#department-management)
    - [Location Management](#location-management)
    - [Dashboard](#dashboard)
    - [API](#api)
  - [Screenshots](#screenshots)
    - [GetAllEmployees](#getallemployees)
  - [](#-1)
    - [GetAllLocations](#getalllocations)
  - [](#-2)
    - [GetAllDepartments](#getalldepartments)
  - [](#-3)
    - [GetEmployeesByManager](#getemployeesbymanager)
  - [](#-4)
  - [Setup Instructions](#setup-instructions)
    - [Prerequisites](#prerequisites)
    - [Backend Setup](#backend-setup)
    - [Frontend Setup](#frontend-setup)
    - [API Endpoints Reference](#api-endpoints-reference)
  - [License](#license)

---

## Project Description

The **Employee Management System Portal** is a full-stack web application designed to simplify HR and workforce management. It provides a centralized dashboard to perform complete **CRUD operations** on employees, departments, and office locations.

The backend exposes a RESTful API built with Spring Boot and JPA/Hibernate, connected to a PostgreSQL database. The frontend is a modern Next.js 14 App Router application with a responsive UI that communicates with the backend via Axios.

---

## Project Folder Structure

```
P1/
├── backend/                        # Spring Boot REST API
│   └── src/
│       └── main/
│           ├── java/com/backend/backend/
│           │   ├── config/         # CORS & App configuration
│           │   ├── controller/     # REST Controllers
│           │   ├── dao/            # Data Access Objects
│           │   ├── entity/         # JPA Entities (Employee, Department, Location)
│           │   ├── exception/      # Global exception handling
│           │   ├── repository/     # Spring Data JPA Repositories
│           │   ├── responseStructure/ # Unified API response wrappers
│           │   └── service/        # Business logic layer
│           └── resources/
│               └── application.properties
│
├── frontend/                       # Under Progression
│   └── Readme.md
│
├── .gitignore
└── README.md
```

---

## Tech Stack

### Backend
| Technology      | Version | Purpose                                               |
| --------------- | ------- | ----------------------------------------------------- |
| Java            | 21      | Core language                                         |
| Spring Boot     | 4.0.5   | REST API framework                                    |
| Spring Data JPA | -       | ORM / data access                                     |
| Hibernate       | -       | JPA implementation                                    |
| PostgreSQL      | -       | Production database                                   |
| H2 Database     | -       | In-memory DB for development/testing                  |
| Lombok          | 1.18.36 | Boilerplate reduction                                 |
| Maven           | -       | Build tool                                            |
| CORS            | -       | Cross-origin resource sharing (Spring `@CrossOrigin`) |

### Frontend
| Technology | Version | Purpose |
| ---------- | ------- | ------- |
### Under Progression
<br>
<br>
---

## Features

### Employee Management
- View all employees in a paginated, sortable table
- Add new employees with full form validation
- Edit existing employee details
- Delete employees with confirmation modal
- Search & filter employees by name, department, or location
- View employees by manager

### Department Management
- View all departments
- Create new departments
- Edit department details
- Delete departments

### Location Management
- View all office locations
- Add new locations with manual ID entry
- Edit existing location details
- Delete locations

### Dashboard
- Summary statistics cards (total employees, departments, locations)
- Quick overview of the organization

### API
- RESTful API with consistent response structure
- Paginated employee listing (`/employee/page`)
- Manager-wise employee retrieval (`/employee/manager/{id}`)
- Full CRUD endpoints for all entities
- Global exception handling
- **CORS enabled** — frontend (`http://localhost:3000`) is whitelisted to communicate with the backend

---

## Screenshots

### GetAllEmployees
![GetAllEmployees](./docs/images/GetAllEmployees.png)
---
### GetAllLocations
![GetAllLocations](./docs/images/GetAllLocations.png)
---
### GetAllDepartments
![GetAllDepartments](./docs/images/GetAllDepartments.png)
---
### GetEmployeesByManager
![GetEmployeesByManager](./docs/images/GetEmployeesByManager.png)
---


---

## Setup Instructions

### Prerequisites

Make sure you have the following installed:
- **Java 21** — [Download](https://www.oracle.com/java/technologies/downloads/#java21)
- **Maven** — [Download](https://maven.apache.org/download.cgi)
- **PostgreSQL** — [Download](https://www.postgresql.org/download/)

---

### Backend Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/v4m5h1kr15hn4/spring_boot_employee_system_managemet_portal.git
   ```
   1.1 Navigate to the backend directory
   ```
   cd ../backend
   ```

2. **Configure the database**

   Open `src/main/resources/application.properties` and update your PostgreSQL credentials:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/your_db_name
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **CORS Configuration**

   CORS is pre-configured in `config/` to allow requests from the frontend origin. If your frontend runs on a different port or domain, update the allowed origin in the CORS config class:
   ```java
   // Example: CorsConfig.java
   @CrossOrigin(origins = "http://localhost:3000")
   ```

4. **Run the backend**
   ```bash
   mvn clean install
   ```
   ```
   java -jar target/backend-0.0.1-SNAPSHOT-Based-UpOn-Your-JarFile.jar
   ```
   The API will start at `http://localhost:8080`

---

### Frontend Setup

1. **Navigate to the frontend directory**
   ```bash
   cd ../frontend
   ```
---

### API Endpoints Reference

| Method   | Endpoint                                                  | Description              |
| -------- | --------------------------------------------------------- | ------------------------ |
| `GET`    | `/employee/all`                                           | Get all employees        |
| `GET`    | `/employee/page?page=0&size=8&sortBy=empId&direction=asc` | Get paginated employees  |
| `GET`    | `/employee/{id}`                                          | Get employee by ID       |
| `GET`    | `/employee/manager/{managerId}`                           | Get employees by manager |
| `POST`   | `/employee/save`                                          | Create new employee      |
| `PUT`    | `/employee/{id}`                                          | Update employee          |
| `DELETE` | `/employee/{id}`                                          | Delete employee          |
| `GET`    | `/department/all`                                         | Get all departments      |
| `POST`   | `/department/save`                                        | Create department        |
| `PUT`    | `/department/{id}`                                        | Update department        |
| `DELETE` | `/department/{id}`                                        | Delete department        |
| `GET`    | `/location/all`                                           | Get all locations        |
| `POST`   | `/location/save`                                          | Create location          |
| `PUT`    | `/location/{id}`                                          | Update location          |
| `DELETE` | `/location/{id}`                                          | Delete location          |

---
---

## License

[MIT](https://opensource.org/license/mit/)