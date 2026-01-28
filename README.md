# Attendance Management System

Monorepo containing:
- backend/ — Spring Boot (Java 17) REST API with MySQL and JWT-based security
- frontend/ — React + TypeScript UI (Vite)
- infra/ — Docker Compose, Helm chart, Kubernetes manifests
- .github/workflows/ — CI for build & test

Quick start (local)
1. Copy `.env.example` to `.env` and fill values.
2. Start with Docker Compose:
   docker-compose up --build
3. Backend: http://localhost:8080
4. Frontend: http://localhost:3000

Kubernetes
- A Helm chart is provided in infra/helm/
- Configure `values.yaml` according to your cluster and image registry

Tech stack
- Java 17, Spring Boot, Spring Security (JWT), Spring Data JPA, MySQL
- React + TypeScript, Vite, Material UI
- Docker, Docker Compose, Helm, Kubernetes
- GitHub Actions for CI

License: MIT
