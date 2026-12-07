# Library Management System (Spring Boot)

REST API for running a small library. It manages books, authors and members, and records borrowing transactions.

## Features

- **Books:** add, update, delete, list all, and look up by ISBN.
- **Authors:** full CRUD.
- **Users (members):** full CRUD.
- **Transactions:** record when a member borrows or returns a book, and view the history.

## Tech stack

Java 22 · Spring Boot 3.3 · Spring Web · Spring Data JPA (Hibernate) · MySQL · Lombok · Maven

## Project structure

Layered design per domain: controller → service interface → service implementation → JPA repository.

```
src/main/java/com/example/demo/
├── book/
├── author/
├── user/
└── transaction/
```

## API

| Resource | Base path | Endpoints |
|---|---|---|
| Books | `/book` | `GET /getBooks`, `GET /getBook/{isbn}`, `POST /add`, `PUT /update/{isbn}`, `DELETE /delete/{isbn}` |
| Authors | `/author` | `GET /getAuthors`, `GET /getAuthor/{id}`, `PUT /createAuthor`, `POST /updateAuthor/{id}`, `DELETE /deleteAuthor/{id}` |
| Users | `/api/user` | `GET /getUserById/{id}`, `POST /save`, `PUT /update/{id}`, `DELETE /delete/{id}` |
| Transactions | `/api/transaction` | `GET /getTransactions`, `GET /getHistory/{id}`, `POST /saveRecord`, `PUT /updateRecord/{id}`, `DELETE /deleteRecord/{id}` |

## Running locally

Requirements: Java 22+, MySQL 8, with a database called `demo`.

```bash
export DB_USERNAME=root
export DB_PASSWORD=your_password
./mvnw spring-boot:run
```

The API starts on `http://localhost:9092`.
