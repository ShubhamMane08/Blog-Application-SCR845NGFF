
-----

# RESTful Blog Application API 📝

A robust and secure backend API for a modern blog application, featuring complete CRUD functionality for posts and comments, with JWT-based user authentication.

-----

## 📚 Table of Contents
* [About The Project](#about-the-project)
* [Key Features](#key-features)
* [Built With](#built-with)
* [Getting Started](#getting-started)
  * [Prerequisites](#prerequisites)
  * [Installation](#installation)
* [API Reference](#api-reference)
* [Project Structure](#project-structure)
* [License](#license)


-----

## 🎯 About The Project

This project provides a complete RESTful API for a blog platform. It serves as the backend engine, handling all business logic, data persistence, and security. It allows users to register, create content, and interact with posts through comments. The primary goal is to deliver a scalable and secure API that can be consumed by any front-end client (e.g., a React, Angular, or Vue.js application).

-----

## 🚀 Key Features

  * **Secure User Authentication**: End-to-end user authentication using JWT, including registration and login.
  * **Full Post Management**: Complete CRUD (Create, Read, Update, Delete) operations for blog posts.
  * **Interactive Comment System**: Full CRUD functionality for comments on posts.
  * **Protected Routes**: Role-based access control ensures that only authenticated users can create or modify content.
  * **Relational Database**: All data is efficiently managed and stored in a MySQL database.

-----

## 🛠️ Built With

This project leverages a modern and powerful Java technology stack:

  * [Spring Boot 3](https://spring.io/projects/spring-boot)
  * [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
  * [Spring Security](https://spring.io/projects/spring-security)
  * [Hibernate](https://hibernate.org/)
  * [MySQL](https://www.mysql.com/)
  * [Apache Maven](https://maven.apache.org/)
  * [Spring DevTools](https://www.google.com/search?q=https://docs.spring.io/spring-boot/docs/current/reference/html/using.html%23using.devtools)

-----

## 🏁 Getting Started

Follow these steps to set up the project locally.

### Prerequisites

Make sure you have the following software installed on your machine:

  * JDK (Java Development Kit) 17 or newer
  * Apache Maven
  * MySQL Workbench (or any MySQL database server)

### Installation

1.  **Clone the repository:**
    ```sh
    git clone https://github.com/ShubhamMane08/Blog-Application-SCR845NGFF
    cd Blog-Application-SCR845NGFF
    ```
2.  **Create and Configure the Database:**
      * In MySQL Workbench, create a new schema (e.g., `blog_db`).
      * Navigate to `src/main/resources/application.properties` and update the database configuration with your local credentials:
    <!-- end list -->
    ```properties
    # MySQL Database Configuration
    spring.datasource.url=jdbc:mysql://localhost:3306/blog_db
    spring.datasource.username=your_mysql_username
    spring.datasource.password=your_mysql_password

    # Hibernate Configuration
    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true
    ```
3.  **Run the application:**
    ```sh
    mvn spring-boot:run
    ```
    The API will be running on `http://localhost:8080`.

-----

## 📖 API Reference

The API provides endpoints for authentication, posts, and comments.

### Authentication

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/register` | Registers a new user. |
| `POST` | `/login` | Authenticates a user and returns a JWT. |

### Blog Posts

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/posts` | Get a list of all posts. |
| `GET` | `/posts/{id}` | Get a single post by ID. |
| `POST`| `/posts` | Create a new post (Auth required). |
| `PUT` | `/posts/{id}` | Update an existing post (Auth required).|
| `DELETE`| `/posts/{id}`| Delete a post (Auth required). |

#### Example: Create a new post

`POST /posts`

**Request Body:**

```json
{
  "title": "My First Post with Spring Boot",
  "content": "This is the content of my very first post!"
}
```

**Success Response (201 Created):**

```json
{
  "id": 1,
  "title": "My First Post with Spring Boot",
  "content": "This is the content of my very first post!",
  "authorId": 101,
  "createdAt": "2025-09-23T12:00:00Z"
}
```

-----

## 📂 Project Structure

The project follows the standard Maven directory structure, organized for scalability.

```
└── src
    ├── main
    │   ├── java
    │   │   └── com/example/blog
    │   │       ├── config      // Security, JWT filters, etc.
    │   │       ├── controller  // REST API controllers
    │   │       ├── entity      // JPA entities (database models)
    │   │       ├── repository  // Spring Data JPA repositories
    │   │       ├── service     // Business logic
    │   │       └── BlogApplication.java
    │   └── resources
    │       └── application.properties
    └── test
        └── java
            └── com/example/blog // Unit and integration tests
```

-----

## 📜 License

This project is licensed under the MIT License. See the `LICENSE` file for details.
