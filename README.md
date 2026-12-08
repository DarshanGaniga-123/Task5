# Spring Security 6 + JWT Authentication — Task 05

Java 17 / Spring Boot 3.3.5 project using Spring Security 6, BCrypt and stateless JWT Bearer authentication.

## Features
- `SecurityFilterChain` with public, USER/ADMIN and ADMIN-only routes.
- Custom `UserDetailsService` backed by an H2/JPA user repository.
- BCrypt password hashing for registration.
- JWT creation, signature verification, expiry validation and a `OncePerRequestFilter`.
- Stateless sessions (`SessionCreationPolicy.STATELESS`).
- Custom JSON `AuthenticationEntryPoint` for unauthenticated protected requests.
- Postman collection at `postman/Spring-Security6-JWT.postman_collection.json`.

## Run locally
Requirements: JDK 17+ and Maven 3.8+.

```bash
mvn clean test
mvn spring-boot:run
```

Application base URL: `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/public/hello` | Public |
| GET | `/api/user/profile` | USER or ADMIN |
| GET | `/api/admin/dashboard` | ADMIN |

### Register
`POST /api/auth/register`
```json
{"username":"darshan","password":"Password@123"}
```
Registration always assigns `USER`; public registration cannot create administrators.

### Login
`POST /api/auth/login`
```json
{"username":"darshan","password":"Password@123"}
```
Copy `accessToken` from the response.

### Call a protected endpoint
Add this HTTP header:
`Authorization: Bearer <accessToken>`

The newly registered account can access `/api/user/profile`. It cannot access `/api/admin/dashboard`.

## Postman
Import the collection JSON file in the `postman` folder. Set `baseUrl` to `http://localhost:8080`. Run Register, then Login, then the public and protected endpoint requests. The login request stores the returned token in the collection variable `token`.

## Admin test account
For safety, public registration never accepts a role field. To test the ADMIN endpoint locally, create an admin user through a trusted local database/admin process and store a BCrypt-encoded password with role `ADMIN`. Do not expose admin creation as a public endpoint.

## JWT secret
The default secret is for local demonstration only. For deployment set `JWT_SECRET` to a securely generated random secret of at least 32 bytes. Never commit production secrets.

## GitHub submission
Commit the full project, including `pom.xml`, `src`, `postman`, and `README.md`. Do not commit `target/` or real secrets.
