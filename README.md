# 🚀 Marvellous Full Stack Project

<p align="center">
  <img src="https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring_Boot-Framework-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/MongoDB-Database-47A248?style=for-the-badge&logo=mongodb&logoColor=white" />
</p>
## 🌟 Project Overview

**Marvellous Full Stack Project** is a web-based application developed using Java, Spring Boot, and MongoDB.

The main purpose of this project is to manage batch-related information through a structured application.

This project follows a layered architecture, where different components are responsible for handling HTTP requests, business logic, data management, and database operations.

It demonstrates the practical implementation of Spring Boot concepts and MongoDB integration.

---

## 🎯 Project Objectives

- To understand Spring Boot application development.
- To implement layered architecture.
- To connect a Spring Boot application with MongoDB.
- To understand the role of Controller, Service, Entity, and Repository.
- To perform database operations through the application.
- To understand how frontend and backend components work together.

---

## 🛠️ Technologies Used

| Technology             | Purpose                   |
| ---------------------- | ------------------------- |
| ☕ Java                 | Backend Programming       |
| 🍃 Spring Boot         | Backend Framework         |
| 🍃 Spring Data MongoDB | Database Integration      |
| 🍃 MongoDB             | NoSQL Database            |
| 🌐 HTML                | Web Page Structure        |
| 🎨 CSS                 | Web Page Styling          |
| ⚡ JavaScript           | Client-side Functionality |
| 📦 Maven               | Dependency Management     |
| 🔥 Postman             | API Testing               |
| 🐙 Git & GitHub        | Version Control           |

---

## 📂 Project Folder Structure

```text
MarvellousFullStackProject
│
├── .mvn
│   └── wrapper
│
├── src
│   │
│   ├── main
│   │   │
│   │   ├── java
│   │   │   └── com.marvellous.MarvellousFullStackProject
│   │   │       │
│   │   │       ├── Controller
│   │   │       │   ├── BatchEntryController.java
│   │   │       │   └── HealthCheck.java
│   │   │       │
│   │   │       ├── Entity
│   │   │       │   └── BatchEntry.java
│   │   │       │
│   │   │       ├── Repository
│   │   │       │   └── BatchEntryRepository.java
│   │   │       │
│   │   │       ├── Service
│   │   │       │   └── BatchEntryService.java
│   │   │       │
│   │   │       └── MarvellousFullStackProjectApplication.java
│   │   │
│   │   └── resources
│   │       ├── static
│   │       │   └── index.html
│   │       │
│   │       └── application.properties
│   │
│   └── test
│       └── java
│
├── .gitignore
├── .gitattributes
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## 🏗️ Application Architecture

This project follows a layered architecture.

```mermaid
flowchart TD
    A["🌐 Frontend<br/>HTML, CSS, JavaScript"]
    B["🎮 Controller Layer<br/>BatchEntryController"]
    C["⚙️ Service Layer<br/>BatchEntryService"]
    D["📁 Repository Layer<br/>BatchEntryRepository"]
    E["🗄️ Database<br/>MongoDB"]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> D
    D --> C
    C --> B
    B --> A
```

### 🔹 1. Controller Layer

**File:** `BatchEntryController.java`

- Handles incoming HTTP requests.
- Accepts requests from the client.
- Communicates with the Service Layer.
- Returns appropriate responses to the client.

**HealthCheck.java**

- Used to check the health or availability of the application.

### 🔹 2. Entity Layer

**File:** `BatchEntry.java`

- Represents the data structure of the application.
- Defines the properties of a batch entry.
- Maps Java objects with MongoDB documents.

### 🔹 3. Service Layer

**File:** `BatchEntryService.java`

- Contains the business logic of the application.
- Processes requests received from the Controller.
- Communicates with the Repository Layer.

### 🔹 4. Repository Layer

**File:** `BatchEntryRepository.java`

- Responsible for database communication.
- Uses Spring Data MongoDB.
- Helps perform database operations.

### 🔹 5. Database Layer

**Database:** MongoDB

- Stores application data.
- Uses a NoSQL document-based structure.
- Stores records as documents inside collections.

---

## ✨ Key Features

- Spring Boot-based backend application.
- MongoDB database integration.
- Layered application architecture.
- Separate Controller, Service, Entity, and Repository packages.
- REST API-based communication.
- Frontend resources available in the static folder.
- Maven-based dependency management.

---

## 🗄️ Database Information

**Database:** MongoDB

MongoDB is a NoSQL database that stores data in document format.

In this project, Spring Data MongoDB is used to connect the Spring Boot application with MongoDB.

The `BatchEntry` entity represents the batch-related data handled by the application.

---

## 📚 Important Spring Boot Concepts Used

| Concept                  | Description                             |
| ------------------------ | --------------------------------------- |
| `@SpringBootApplication` | Main Spring Boot application annotation |
| `@RestController`        | Handles REST API requests               |
| `@Service`               | Defines the service layer               |
| `@Document`              | Maps a Java class to a MongoDB document |
| `@Id`                    | Identifies the document ID              |
| `MongoRepository`        | Provides MongoDB repository operations  |
| Dependency Injection     | Manages object dependencies             |

---

## ▶️ How to Run the Project

### Prerequisites

Make sure the following software is installed:

- Java JDK
- Maven
- MongoDB
- IDE (IntelliJ IDEA / Eclipse / VS Code)
- Postman (for API testing)

### Step 1: Clone the Repository

```bash
git clone https://github.com/manishatathod04/Marvellous-FullStack-Portal.git
```

### Step 2: Open the Project

Open the project in your preferred IDE.

### Step 3: Configure MongoDB

Make sure MongoDB is installed and running.

Check the MongoDB connection configuration in:

```text
src/main/resources/application.properties
```

### Step 4: Run the Application

Run the main application class:

```text
MarvellousFullStackProjectApplication.java
```

Or use Maven:

```bash
mvn spring-boot:run
```

### Step 5: Test the Application

Use a browser or Postman to test the application's available endpoints.

---

## 🧪 API Testing

Postman can be used to test the REST APIs.

It helps to:

- Send HTTP requests.
- Check server responses.
- Verify API functionality.
- Test backend communication.

---

## 🚀 Future Enhancements

- Add user authentication and authorization.
- Improve frontend design and user experience.
- Add additional batch management features.
- Implement input validation and exception handling.
- Improve application functionality.

---

## 🎓 What I Learned

Through this project, I gained practical knowledge of:

- Java backend development.
- Spring Boot application structure.
- REST API development.
- MongoDB database connectivity.
- Spring Data MongoDB.
- Layered architecture.
- Maven dependency management.
- Git and GitHub.

---

## 👩‍💻 Author

**Manisha Tathod**

🎓 BE Electronics Engineering Graduate | 2026

💻 Aspiring Java Full Stack Developer

📍 Pune, Maharashtra, India



---

\<p align="center">
&#x20; ⭐ If you find this project useful, feel free to explore the repository!
\</p>

\<p align="center">
&#x20; \<b>Thank You for Visiting! 😊\</b>
\</p>
