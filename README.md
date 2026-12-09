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

## CI/CD
- **CI** (`ci.yml`): on every push / pull request -> build, run tests, check the Docker image builds.
- **CD** (`cd.yml`): when you push a tag like `v1.0.0` -> build the image and push it to ghcr.io.

Release example:
    git tag v1.0.0
    git push origin v1.0.0
