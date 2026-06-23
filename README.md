# 🚀 Job Portal — Backend

A RESTful backend for a Job Portal application built with **Spring Boot 4** and **PostgreSQL**. Provides full CRUD operations and keyword-based search for job postings, with Docker support for containerised deployment.

🔗 **Frontend Repo:** [JobApplication_Frontend](https://github.com/Sathish292004/JobApplication_Frontend)
🌐 **Live Frontend:** [job-portal-three-lemon.vercel.app](https://job-portal-three-lemon.vercel.app/)

---

## ✨ Features

- 📋 List all job postings
- 🔍 Keyword-based job search
- ➕ Create new job postings
- ✏️ Update existing jobs
- 🗑️ Delete job postings
- 🗄️ PostgreSQL database integration via Spring Data JPA
- 📊 Health & metrics endpoint via Spring Boot Actuator
- 🐳 Docker-ready with multi-stage build

---

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 21 | Language |
| Spring Boot | 4.1.0 | Application framework |
| Spring Web MVC | — | REST controllers |
| Spring Data JPA | — | ORM / database layer |
| PostgreSQL | — | Relational database |
| Lombok | — | Boilerplate reduction |
| Spring Boot Actuator | — | Health & monitoring endpoints |
| Maven | — | Build tool |
| Docker | — | Containerisation |

---

## 📂 Project Structure

```
JobApplication_Backend/
├── src/
│   └── main/
│       ├── java/
│       │   └── Sathish292004/JobApplication/
│       │       ├── controller/    # REST controllers
│       │       ├── service/       # Business logic
│       │       ├── repository/    # Spring Data JPA interfaces
│       │       └── model/         # Entity classes
│       └── resources/
│           └── application.properties   # DB & app configuration
├── Dockerfile
├── pom.xml
├── mvnw / mvnw.cmd
└── .gitignore
```

### Architecture

```
HTTP Request
     ↓
  Controller          (REST endpoints)
     ↓
  Service             (Business logic)
     ↓
  Repository          (Spring Data JPA)
     ↓
  PostgreSQL Database
```

---

## ⚙️ Getting Started

### Prerequisites

- [Java 21](https://adoptium.net/)
- [Maven](https://maven.apache.org/) (or use the included `mvnw` wrapper)
- [PostgreSQL](https://www.postgresql.org/) running locally (or via Docker)

### Installation

```bash
# 1. Clone the repository
git clone https://github.com/Sathish292004/JobApplication_Backend.git

# 2. Navigate into the project
cd JobApplication_Backend
```

### Database Configuration

Open `src/main/resources/application.properties` and set your PostgreSQL credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Run the Application

```bash
./mvnw spring-boot:run
```

Or on Windows:

```bash
mvnw.cmd spring-boot:run
```

The server starts on **http://localhost:8080**.

---

## 🔗 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/jobPosts` | Get all job postings |
| `GET` | `/jobPost/{id}` | Get a single job by ID |
| `GET` | `/jobPosts/keyword/{keyword}` | Search jobs by keyword |
| `POST` | `/jobPost` | Create a new job posting |
| `PUT` | `/jobPost` | Update an existing job posting |
| `DELETE` | `/jobPost/{id}` | Delete a job posting |

### Example Request Body (POST / PUT)

```json
{
  "postProfile": "Java Developer",
  "postDesc": "Looking for a skilled Java developer with Spring Boot experience.",
  "reqExperience": 2,
  "postTechStack": ["Java", "Spring Boot", "PostgreSQL"]
}
```

### Actuator Endpoints

| Endpoint | Description |
|---|---|
| `GET /actuator/health` | Application health status |
| `GET /actuator/info` | Application info |

---

## 🐳 Docker

A multi-stage `Dockerfile` is included for building and running the application in a container.

### Build the Docker Image

```bash
docker build -t job-portal-backend .
```

### Run the Container

```bash
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/your_database \
  -e SPRING_DATASOURCE_USERNAME=your_username \
  -e SPRING_DATASOURCE_PASSWORD=your_password \
  job-portal-backend
```

### Dockerfile Overview

The image uses a **multi-stage build** with `eclipse-temurin:21-jdk`:

1. **Build stage** — compiles the project with Maven (`./mvnw clean package -DskipTests`)
2. **Runtime stage** — copies the JAR and runs it on port `8080`

---

## 👨‍💻 Author

**Sathish Kumar B**

🔗 GitHub: [github.com/Sathish292004](https://github.com/Sathish292004)

---

⭐ If you found this useful, consider giving the repo a star!
