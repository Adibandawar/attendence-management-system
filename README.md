# Attendance Management System

Monorepo containing:

- **backend/** — Spring Boot (Java 17) REST API with MySQL and JWT-based security
- **frontend/** — React + TypeScript UI (Vite)
- **infra/** — Docker Compose, Helm chart, Kubernetes manifests
- **.github/workflows/** — CI for build & test

---

## Quick Start (Local)

1. Copy `.env.example` to `.env` and fill required values.
2. Start services using Docker Compose:
   ```bash
   docker-compose up --build
