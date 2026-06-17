# 🚀 Job Portal Backend

A RESTful Job Portal backend built using Spring Boot. The application provides APIs for managing job postings, including creating, reading, updating, deleting, and searching jobs. Data is stored in PostgreSQL and exposed through REST endpoints.

## ✨  Features

* Get all job postings
* Get job by ID
* Search jobs by keyword
* Add new job postings
* Update existing jobs
* Delete job postings
* PostgreSQL database integration
* RESTful API architecture

## 🛠️ Tech Stack

* Java 21
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Maven
* REST API

## 📂 Architecture

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
PostgreSQL Database
```

## ⚙️ Installation

```bash
git clone https://github.com/Sathish292004/JobApplication_Backend.git
```

```bash
cd JobApplication_Backend
```

## 🗄️ Configuration

Configure your PostgreSQL database credentials in the `application.properties` file before running the application.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password
```

Run:

```bash
mvn spring-boot:run
```

## 🔗 API Endpoints

| Method | Endpoint                    | Description   |
| ------ | --------------------------- | ------------- |
| GET    | /jobPosts                   | Get all jobs  |
| GET    | /jobPost/{id}               | Get job by ID |
| GET    | /jobPosts/keyword/{keyword} | Search jobs   |
| POST   | /jobPost                    | Add job       |
| PUT    | /jobPost                    | Update job    |
| DELETE | /jobPost/{id}               | Delete job    |


## 👨‍💻 Author

### Sathish Kumar B

🔗 GitHub: https://github.com/Sathish292004

---

⭐ If you found this project useful, consider giving it a star!
