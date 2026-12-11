<div align="center">

<img src="./Images/BannerNew.png" alt="Criminal Records Management System Banner" width="100%" />

# ⚖️ Criminal Records Management System

### Role-Based Law Enforcement Record & FIR Management Platform (Spring Boot + React + Java Swing + MySQL)

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.6-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![React](https://img.shields.io/badge/React-18_+_Vite-61DAFB?style=for-the-badge&logo=react&logoColor=black)](https://react.dev/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![JWT](https://img.shields.io/badge/Security-Spring_Security_+_JWT-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)](https://jwt.io/)
[![Docker](https://img.shields.io/badge/Docker-Compose_Ready-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://www.docker.com/)

<br />

**[✨ Features](#-key-features)** · **[🏗️ Architecture](#%EF%B8%8F-system-architecture)** · **[📐 Diagrams](#-uml--er-diagrams)** · **[⚡ Quick Start](#-quick-start)** · **[📸 Screenshots](#-interface-screenshots)**

</div>

---

## 📌 Overview

The **Criminal Records Management System** digitalizes and streamlines traditional paper-based police record keeping. It enables authorized law enforcement officials to securely create, search, update, and manage **Criminal Profiles**, **First Information Reports (FIRs)**, and **Operator Accounts** backed by a relational **MySQL** database.

This repository includes **two complete application stacks** sharing the same `CriminalApplication` MySQL schema:

1. **🌐 Modern Full-Stack Web Application (`backend/` + `frontend/` + `docker-compose.yml`)**:
   - **Spring Boot 3.2** REST API with **Spring Security + JWT authentication**, **Spring Data JPA**, validation, and interactive **Swagger / OpenAPI** documentation.
   - **React 18 + Vite** web client powered by Axios.
   - One-command containerized deployment via **Docker Compose** (`backend`, `frontend`, `mysql:8.0`).
2. **🖥️ Classic Desktop GUI Application (`src/CriminalManagementSystem/`)**:
   - Standalone **Java Swing + JDBC** desktop suite (`LogIn`, `AdminPage`, `OperatorPage`) with a one-click Windows launcher (`run-login.bat`).

---

## ✨ Key Features

| Module | Capabilities |
| :--- | :--- |
| **🔐 Role-Based Access Control** | Separate **Administrator** and **Operator** authentication flows with JWT-secured APIs (web) and role-checked login (desktop). |
| **👤 Operator Management** *(Admin)* | Add, view, update, and remove law enforcement operator accounts. |
| **📄 FIR Lifecycle Management** | Register new First Information Reports (FIRs), retrieve case records, update investigation details, and delete obsolete entries. |
| **🗂️ Criminal Profile Management** | Store, search, update, and delete criminal dossiers linked relationally to FIR records (cascading consistency on updates/deletes). |
| **📚 OpenAPI / Swagger Docs** | Auto-generated interactive REST API explorer via `springdoc-openapi` on the Spring Boot backend. |
| **🐳 Dockerized Multi-Service Setup** | Pre-configured `docker-compose.yml` orchestrating MySQL 8.0, Spring Boot (`:8080`), and React (`:3000`). |

### Role Permissions Matrix

| Operation | Administrator | Operator |
| :--- | :---: | :---: |
| Manage Operators (Add / Update / View / Delete) | ✅ | ❌ |
| Register / Update / Delete FIR Records | ✅ | ❌ |
| Retrieve / Search FIR Records | ✅ | ✅ |
| Update / Delete Criminal Records | ✅ | ❌ |
| Retrieve / Search Criminal Records | ✅ | ✅ |

---

## 🏗️ System Architecture

```mermaid
flowchart TB
    subgraph Clients
        Web["React 18 + Vite Web UI\n(frontend/ :3000)"]
        Desktop["Java Swing Desktop App\n(src/CriminalManagementSystem)"]
    end

    subgraph Backend["Spring Boot 3.2 REST API (backend/ :8080)"]
        Sec["Spring Security + JWT Filter"]
        Ctrl["Controllers\nAuth · Criminal · FIR · Operator"]
        Svc["Service Layer + JPA Repositories"]
        Sec --> Ctrl --> Svc
    end

    DB[("MySQL 8.0 Database\nCriminalApplication (:3306)")]

    Web -->|"Axios + Bearer JWT"| Sec
    Svc -->|"Spring Data JPA"| DB
    Desktop -->|"JDBC (mysql-connector-java)"| DB
```

---

## 📐 UML & ER Diagrams

- **UML Diagram**: [📄 View UML Diagram (PDF)](./UML%20Diagram/UML.pdf)
- **Entity-Relationship Diagram**: [🖼️ View Full ER Diagram](./ER%20Diagram/ER%20Diagram%20-%20Criminal%20Management%20System.png)

<p align="center">
  <img src="./ER%20Diagram/ER%20Diagram%20-%20Criminal%20Management%20System.png" alt="ER Diagram - Criminal Management System" width="85%" />
</p>

---

## 📁 Project Structure

```text
Criminal-records-management-system/
├── docker-compose.yml              # Multi-container orchestration (backend, frontend, MySQL 8)
├── run-login.bat                   # One-click Windows compile & launch for Swing desktop app
├── backend/                        # Spring Boot 3.2 + Spring Security + JWT + JPA
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/main/java/com/criminalmanagement/
│       ├── config/                 # SecurityConfig, OpenApiConfig, DataSeeder, WebConfig
│       ├── controller/             # AuthController, CriminalController, FirController, OperatorController
│       ├── dto/                    # LoginRequest, JwtResponse
│       ├── entity/                 # CriminalEntity, FirEntity, OperatorEntity, UserEntity
│       ├── repository/             # Spring Data JPA repositories
│       ├── security/               # JwtTokenProvider, JwtAuthenticationFilter, CustomUserDetailsService
│       └── service/                # Business logic services
├── frontend/                       # React 18 + Vite + Axios Web UI
│   ├── package.json
│   └── src/                        # App.jsx, Login.jsx, styles.css
├── src/CriminalManagementSystem/   # Classic Java Swing + JDBC Desktop App
│   ├── LogIn.java
│   ├── AdminPage.java
│   ├── OperatorPage.java
│   └── SQLConnection.java
├── ER Diagram/                     # Entity-Relationship diagram assets
├── UML Diagram/                    # System UML documentation
├── SCREEN-SHOTS/                   # Application UI screenshots
└── REPORT/                         # Project report documentation
```

---

## ⚡ Quick Start

### Option 1: Full-Stack Web App with Docker Compose (Recommended)

```bash
git clone https://github.com/Gaurav-Builds/Criminal-records-management-system.git
cd Criminal-records-management-system

docker compose up --build
```

- **Frontend Web UI**: `http://localhost:3000`
- **Backend REST API**: `http://localhost:8080`
- **Swagger / OpenAPI Docs**: `http://localhost:8080/swagger-ui.html`

### Option 2: Run Spring Boot + React Manually

```bash
# 1. Ensure MySQL 8 is running with database `CriminalApplication`
# 2. Build & start the Spring Boot backend (also bundles frontend via Maven plugin)
cd backend
mvn spring-boot:run

# (Optional) Run React dev server separately in another terminal
cd ../frontend
npm install
npm run dev
```

### Option 3: Classic Java Swing Desktop App

1. Ensure MySQL is running locally with the `CriminalApplication` database configured in `src/CriminalManagementSystem/SQLConnection.java`.
2. On Windows, simply run:
   ```bat
   run-login.bat
   ```
   Or compile & run manually:
   ```bash
   javac -d bin/classes src/CriminalManagementSystem/*.java
   java -cp "bin/classes;mysql-connector-java-8.0.27/mysql-connector-java-8.0.27.jar" CriminalManagementSystem.LogIn
   ```

> **Default Demo Admin Credentials:** Username `admin` · Password `admin123` *(change immediately in non-local environments).*

---

## 📸 Interface Screenshots

<details open>
<summary><b>🔐 Authentication & Dashboards</b></summary>

<p align="center">
  <img src="./SCREEN-SHOTS/LogIn.png" alt="Login Screen" width="48%" />
  <img src="./SCREEN-SHOTS/Admin1.png" alt="Administrator Dashboard" width="48%" />
</p>
<p align="center">
  <img src="./SCREEN-SHOTS/OperatorPage.png" alt="Operator Dashboard" width="48%" />
  <img src="./SCREEN-SHOTS/RetrieveFIR_OPERATORPAGE.png" alt="Operator FIR Lookup" width="48%" />
</p>

</details>

<details>
<summary><b>📄 FIR & Criminal Record Operations</b></summary>

<p align="center">
  <img src="./SCREEN-SHOTS/RegisterFIR.png" alt="Register FIR" width="48%" />
  <img src="./SCREEN-SHOTS/ViewFIR.png" alt="View FIR" width="48%" />
</p>
<p align="center">
  <img src="./SCREEN-SHOTS/UpdateFIR.png" alt="Update FIR" width="48%" />
  <img src="./SCREEN-SHOTS/DeleteFIR.png" alt="Delete FIR" width="48%" />
</p>
<p align="center">
  <img src="./SCREEN-SHOTS/RetrieveCriminal.png" alt="Retrieve Criminal" width="48%" />
  <img src="./SCREEN-SHOTS/UpdateCriminal.png" alt="Update Criminal" width="48%" />
</p>

</details>

<details>
<summary><b>👤 Operator Management Screens</b></summary>

<p align="center">
  <img src="./SCREEN-SHOTS/OperatorAdd.png" alt="Add Operator" width="48%" />
  <img src="./SCREEN-SHOTS/OperatorView.png" alt="View Operator" width="48%" />
</p>
<p align="center">
  <img src="./SCREEN-SHOTS/OperatorUpdate.png" alt="Update Operator" width="48%" />
  <img src="./SCREEN-SHOTS/OperatorDelete.png" alt="Delete Operator" width="48%" />
</p>

</details>

---

## 👤 Author

**Gaurav Kumar** ([@Gaurav-Builds](https://github.com/Gaurav-Builds))

- 🌐 **Portfolio**: https://buildswithgaurav.vercel.app
- 💻 **GitHub**: https://github.com/Gaurav-Builds
