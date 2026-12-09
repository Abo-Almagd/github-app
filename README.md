# Todo App

Small Spring Boot REST API with PostgreSQL, Docker, Docker Compose and GitHub Actions.

## Run locally
    docker compose up --build

## Endpoints
| Method | Path                     | What it does   |
|--------|--------------------------|----------------|
| GET    | /api/todos               | list all       |
| POST   | /api/todos               | create         |
| PUT    | /api/todos/{id}/toggle   | done / undone  |
| DELETE | /api/todos/{id}          | delete         |

Example:
    curl -X POST localhost:8080/api/todos -H "Content-Type: application/json" -d '{"title":"hello"}'

## CI/CD (.github/workflows/ci.yml)
1. **test** – Maven build and tests
2. **compose-smoke-test** – runs the whole stack with docker compose and hits the API
3. **docker-publish** – pushes the image to ghcr.io (only on main)
