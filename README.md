# Quarkus Java Monolithic Boilerplate

Production-ready Quarkus monolithic boilerplate with modular architecture.

## Features

- Quarkus 3.35+
- Jakarta REST with Jackson
- CDI dependency injection
- Users CRUD example module
- Common error handling & response envelope
- Health endpoint
- Integration tests with REST Assured
- Docker support
- Makefile

## Getting Started

```bash
./mvnw quarkus:dev
```

## Scripts

| Script | Description |
|--------|-------------|
| `make dev` | Run development server |
| `make test` | Run tests |
| `make build` | Build package |
| `make docker-up` | Run with Docker Compose |

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | `/` | Service info |
| GET | `/health` | Health check |
| GET | `/api/v1/users` | List users |
| POST | `/api/v1/users` | Create user |
| GET | `/api/v1/users/{id}` | Get user |
| PATCH | `/api/v1/users/{id}` | Update user |
| DELETE | `/api/v1/users/{id}` | Delete user |
