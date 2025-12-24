# Online Library (Spring Boot)

A 1-person final project that meets the stated requirements: Spring Boot 3, Security (JWT), roles (ADMIN/USER/LIBRARIAN), DTOs, MapStruct, Liquibase, JPA, layered architecture, unit tests, Postman collection, and GitHub-ready docs.

## Tech stack
- Spring Boot 3.3.x (Web, Security, Validation, Data JPA, Liquibase)
- PostgreSQL (prod/dev)
- JJWT 0.11.5 (JWT)
- MapStruct 1.5.5
- Lombok
- JUnit 5, Mockito

## Domain (entities)
- User, Role
- Author, Genre, Book

## How to run (local PostgreSQL)
1) Start PostgreSQL (Docker):
```
docker run --name library-db -e POSTGRES_PASSWORD=postgres -e POSTGRES_USER=postgres -e POSTGRES_DB=library -p 5432:5432 -d postgres:16
```
2) Configure `src/main/resources/application.yml` if you changed credentials.
3) Build and run:
```
./gradlew clean bootRun
```
On Windows PowerShell:
```
./gradlew.bat clean bootRun
```
4) Liquibase will run automatically and seed roles. On first start, an admin user is created:
- email: admin@library.local
- password: Admin#12345

## API summary
- Auth: `POST /api/auth/register`, `POST /api/auth/login`, `GET /api/auth/me`, `PATCH /api/auth/profile`, `POST /api/auth/change-password`
- Admin users: `POST /api/admin/users`, `PATCH /api/admin/users/{id}/roles`, `PATCH /api/admin/users/{id}/block`, `PATCH /api/admin/users/{id}/unblock`, `DELETE /api/admin/users/{id}`, `GET /api/admin/users`
- Catalog: Books `/api/books`, Authors `/api/authors`, Genres `/api/genres` (CRUD)

Security:
- Public: `/api/auth/register`, `/api/auth/login`
- All other endpoints require JWT (`Authorization: Bearer <token>`)
- Role-based checks are on service methods with `@PreAuthorize`

## Postman collection
Import `docs/postman/online-library.postman_collection.json`.
- Set environment var `baseUrl=http://localhost:8080`
- After login, set `token` variable to the returned JWT

## Tests
Run:
```
./gradlew test
```

## Project structure
- config, security, entity, dto.request, dto.response, mapper, repository, service, controller, exception
- Liquibase changelogs in `src/main/resources/db/changelog`

## Notes
- Change `app.jwt.secret` in `application.yml` to a long, random secret.
- Sample data can be added via Liquibase changesets (see v3 example) or controllers.

## License
MIT
