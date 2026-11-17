<div align="center">

# EazyPG

### Paying Guest Accommodation Management Platform

A full-stack platform for discovering PG accommodations and managing properties, rooms, bookings, and payments.

<p>
  <img src="https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17" />
  <img src="https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/React-Frontend-61DAFB?style=for-the-badge&logo=react&logoColor=20232A" alt="React" />
  <img src="https://img.shields.io/badge/Microservices-Architecture-3972B8?style=for-the-badge" alt="Microservices" />
  <img src="https://img.shields.io/badge/Docker-Ready-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker" />
</p>

[Overview](#-overview) · [Features](#-key-features) · [Screenshots](#-screenshots) · [Architecture](#-architecture) · [Getting Started](#-getting-started)

</div>

---

## ✨ Overview

**EazyPG** is a full-stack web application designed to make paying guest (PG) accommodation easier to discover and manage. It brings tenants, PG owners, and administrators onto one platform, with workflows for property discovery, room management, booking, and payment.

The frontend is built with **React**, while the backend is organized into **Java Spring Boot services**. An API Gateway provides an entry point to backend APIs, and Eureka is included for service discovery.

## 🚀 Key Features

| Feature | Description |
|---|---|
| Authentication | Registration, login, and JWT-based authentication |
| Role-based access | Separate experiences for tenants, PG owners, and administrators |
| Property discovery | Browse PG listings and view property details |
| Search and filters | Search accommodations and narrow results using available filters |
| Room management | Manage room information and availability |
| Booking workflow | Create and review accommodation bookings |
| Payments | Payment workflow integration through the payment service |
| User management | User profile and administration functionality |

> **Implementation note:** Announcement, complaint, and report service folders are present as placeholders in this repository; they are not implemented backend services in the supplied source. External integrations such as Google Places and Razorpay need valid credentials and configuration.

## 🖥️ Screenshots

A look at the EazyPG interface and system design.

<table>
  <tr>
    <td width="50%" align="center">
      <strong>Login</strong><br/>
      <img src="docs/screenshots/login.png" alt="EazyPG login screen" width="100%" />
    </td>
    <td width="50%" align="center">
      <strong>Registration</strong><br/>
      <img src="docs/screenshots/registration.png" alt="EazyPG registration screen" width="100%" />
    </td>
  </tr>
  <tr>
    <td colspan="2" align="center">
      <strong>Home page and PG search</strong><br/>
      <img src="docs/screenshots/home-and-search.png" alt="EazyPG home page and PG search" width="100%" />
    </td>
  </tr>
</table>

## 🏗️ Architecture

The backend is separated by business responsibility. The API Gateway acts as the entry point, while the Eureka Server supports service registration and discovery.

<p align="center">
  <img src="docs/screenshots/microservices-architecture.png" alt="EazyPG microservices architecture diagram" width="88%" />
</p>

<p align="center"><strong>Example service interaction</strong></p>

<p align="center">
  <img src="docs/screenshots/service-interaction-sequence.png" alt="EazyPG service interaction sequence diagram" width="88%" />
</p>

### Technology Stack

| Layer | Technologies |
|---|---|
| Frontend | React, React Router, Redux Toolkit, Axios, Bootstrap |
| Backend | Java 17, Spring Boot 3.x, Spring Security, Spring Data JPA / Hibernate |
| Service architecture | Microservices, Spring Cloud Gateway, Eureka Discovery, OpenFeign |
| Databases | MySQL and PostgreSQL configurations |
| Build tools | Maven, npm |
| Containerization | Docker, Docker Compose |

### Repository Structure

```text
EazyPG/
├── backend/
│   ├── api-gateway/
│   ├── auth-service/
│   ├── booking-service/
│   ├── eureka-server/
│   ├── payment-service/
│   ├── property-service/
│   ├── user-service/
│   ├── announcement-service/   # placeholder
│   ├── complaint-service/      # placeholder
│   └── report-service/         # placeholder
├── frontend/
│   ├── public/
│   └── src/
├── docs/
│   └── screenshots/
├── .env.example
├── .gitignore
├── docker-compose.yml
└── README.md
```

## 🛠️ Getting Started

### Prerequisites

- Java 17
- Maven 3.9+
- Node.js 18+ and npm
- MySQL 8+
- PostgreSQL 16+ for the user-service configuration
- Docker Desktop (optional)

### 1. Clone the repository

```bash
git clone https://github.com/Srijan264/EazyPG--Paying-Guest-Management-System.git
cd EazyPG--Paying-Guest-Management-System/EazyPG
```

### 2. Configure environment variables

Copy `.env.example` to `.env` in the project root and replace the placeholders with your local configuration.

```bash
# macOS / Linux
cp .env.example .env

# Windows PowerShell
Copy-Item .env.example .env
```

Configure database credentials, external API keys, payment credentials, and a deployment-specific JWT keystore as required by your environment. The JWT keystore is intentionally not included in this repository.

### 3. Run the frontend

```bash
cd frontend
npm install
npm start
```

The React development server normally runs at `http://localhost:3000`.

### 4. Build the backend

From the `EazyPG` project root:

```bash
mvn -f backend/pom.xml clean package -DskipTests
```

To run services individually, start the Eureka Server first, followed by the required services and API Gateway. For example:

```bash
cd backend/eureka-server
./mvnw spring-boot:run
```

Open separate terminals for the other services. Use `mvn spring-boot:run` for modules that do not include a Maven wrapper. On Windows, use `mvnw.cmd` where available.

### 5. Run with Docker Compose (optional)

From the `EazyPG` project root, after configuring `.env`:

```bash
docker compose up --build
```

To stop the containers:

```bash
docker compose down
```

Review environment variables, database readiness, service dependencies, and external credentials before using the Compose setup beyond local development.

## 🔐 Security Notes

- Never commit `.env` files, private keys, JWT keystores, or production credentials.
- Use unique credentials and a deployment-specific JWT signing key.
- Rotate any credentials that may have been exposed in earlier versions of the project.
- Configure CORS, payment callbacks, and database network access for your deployment.

## 👨‍💻 Author

**Srijan**

---

<div align="center">
  <sub>Built as a full-stack PG accommodation management project.</sub>
</div>
