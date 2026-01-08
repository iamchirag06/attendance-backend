<div align="center">

# 📊 AttendancePro Backend

### Modern Attendance Management System

[![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)](https://www.java.com)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.1-brightgreen?style=for-the-badge&logo=spring)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue?style=for-the-badge&logo=postgresql)](https://www.postgresql.org)
[![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?style=for-the-badge&logo=docker)](https://www.docker.com)

A powerful and scalable Spring Boot backend service for seamless attendance tracking with RESTful APIs.

[Features](#-features) • [Quick Start](#-quick-start) • [Documentation](#-project-structure) • [Contributing](#-contributing)

</div>

---

## ✨ Features

- 🚀 High performance with Spring Boot 4.0.1
- 🔐 Environment-based configuration with `spring-dotenv`
- 🐳 Docker-ready for easy deployment
- 📊 Clean RESTful APIs
- 💾 PostgreSQL persistence with Spring Data JPA
- 🎯 Lombok to reduce boilerplate
- 🧪 Test-ready setup

---

## 🛠️ Tech Stack

| Category | Technology |
|----------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 4.0.1 |
| Database | PostgreSQL |
| Build Tool | Maven (Wrapper included) |
| ORM | Spring Data JPA |
| Web | Spring Web MVC |
| Utilities | Lombok, spring-dotenv |

---

## 📁 Project Structure

```
backend/
├── src/main/java/com/attendance/backend/
│   ├── config/          # Configuration classes
│   ├── controller/      # REST controllers
│   ├── dto/             # Data Transfer Objects
│   ├── entity/          # JPA entities
│   ├── repository/      # Data repositories
│   ├── service/         # Business logic
│   └── AttendanceBackendApplication.java
├── Dockerfile
├── pom.xml
└── mvnw
```

---

## 🚀 Quick Start

### Prerequisites

| Tool | Version | Download |
|------|---------|----------|
| Java | 17+ | [Download](https://www.oracle.com/java/technologies/downloads/) |
| Maven | 3.8+ (or use `mvnw`) | [Download](https://maven.apache.org/download.cgi) |
| PostgreSQL | Latest | [Download](https://www.postgresql.org/download/) |
| Docker | Latest (optional) | [Download](https://www.docker.com/get-started) |

### Installation

```bash
git clone https://github.com/iamchirag06/attendance-backend.git
cd attendance-backend/backend
```

### Configuration

Create a `.env` file in the `backend` directory:

```env
DB_URL=jdbc:postgresql://localhost:5432/attendance_db
DB_USERNAME=postgres
DB_PASSWORD=yourpassword
SERVER_PORT=8080
```

### Build and Run

<details>
<summary><b>🔨 Using Maven</b></summary>

```bash
# Build
./mvnw clean install

# Run
./mvnw spring-boot:run
```
</details>

<details>
<summary><b>📦 Using JAR</b></summary>

```bash
# Package
./mvnw clean package -DskipTests

# Run JAR
java -jar target/backend-0.0.1-SNAPSHOT.jar
```
</details>

<details>
<summary><b>🐳 Using Docker</b></summary>

```bash
# Build image
docker build -t attendance-backend .

# Run container
docker run -p 8080:8080 \
  -e DB_URL=jdbc:postgresql://host.docker.internal:5432/attendance_db \
  -e DB_USERNAME=postgres \
  -e DB_PASSWORD=yourpassword \
  attendance-backend
```
</details>

Application will be available at:
```
http://localhost:8080
```

---

## 🧪 Testing

```bash
./mvnw test
```

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
   ```bash
   git checkout -b feature/amazing-feature
   ```
3. Commit your changes
   ```bash
   git commit -m "Add amazing feature"
   ```
4. Push the branch
   ```bash
   git push origin feature/amazing-feature
   ```
5. Open a Pull Request

---

<div align="center">

Made with ❤️ by [@iamchirag06](https://github.com/iamchirag06)

⭐ If this project helps you, please consider starring the repo!

[Report Bug](https://github.com/iamchirag06/attendance-backend/issues) • [Request Feature](https://github.com/iamchirag06/attendance-backend/issues)

</div>
