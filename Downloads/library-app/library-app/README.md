# Library Management System — Spring Boot

A full-stack Spring Boot application managing **Books** and **Authors** with JPA, JSP views, and full CRUD support.

## Tech Stack

- **Spring Boot 3.2** (MVC, Data JPA, Validation)
- **H2** in-memory database (auto-seeded with 10 rows per table)
- **JSP + JSTL** for server-side views
- **JUnit 5 + Mockito** for unit tests

## Project Structure

```
src/main/java/com/library/
├── LibraryApplication.java          # Main entry point
├── entity/
│   ├── Author.java                  # @Entity with @OneToMany
│   ├── Book.java                    # @Entity with @ManyToOne
│   └── BookAuthorDTO.java           # DTO for inner join results
├── repository/
│   ├── AuthorRepository.java        # JpaRepository + custom queries
│   └── BookRepository.java          # Inner join JPQL query
├── service/
│   ├── AuthorService.java           # Business logic + exception handling
│   ├── BookService.java             # Delegates to repository
│   └── DataSeeder.java              # Populates 10 authors + 10 books on startup
└── controller/
    ├── HomeController.java
    ├── AuthorController.java        # CRUD for authors
    └── BookController.java          # CRUD for books

src/main/webapp/WEB-INF/views/
├── home.jsp
├── authors/  list.jsp | add.jsp | edit.jsp
└── books/    list.jsp | add.jsp | edit.jsp

src/test/java/com/library/
├── service/  AuthorServiceTest.java | BookServiceTest.java
└── repository/ BookRepositoryTest.java
```

## How to Run

```bash
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080)

H2 Console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)  
JDBC URL: `jdbc:h2:mem:librarydb`

## Key Features

| Feature | Implementation |
|---|---|
| Database Population | `DataSeeder` (CommandLineRunner) seeds 10 Authors + 10 Books |
| Create | JSP form → `@PostMapping` → Service → Repository |
| Read (inner join) | `BookRepository.findAllBooksWithAuthors()` — JPQL with `INNER JOIN` |
| Update | Edit form pre-filled via model, `@PostMapping /edit/{id}` |
| Exception Handling | Duplicate ISBN/Author name → `DataIntegrityViolationException` shown in view |
| Validation | `@NotBlank`, `@NotNull` with Spring `BindingResult` |
| Unit Tests | Mockito for service tests, `@DataJpaTest` for repository tests |

## Entity Relationship

```
Author (1) ──── (Many) Book
  - id (PK)           - id (PK)
  - name (unique)     - title
  - nationality       - genre
  - birthYear         - publishedYear
                      - isbn (unique)
                      - author_id (FK)
```
