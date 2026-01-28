# Attendance Management System

Monorepo containing:
- backend/ — Spring Boot (Java 17) REST API with MySQL and JWT authentication
- frontend/ — React (JavaScript) UI (Vite)
- infra/ — Helm chart skeleton
- .github/workflows/ — CI skeleton

Local quick-start (backend):
1) Configure MySQL and update .env.example -> .env or set env vars.
2) Build and run backend:
   cd backend
   mvn -B package
   java -jar target/*.jar

Frontend:
1) cd frontend
2) npm install
3) npm run dev

When ready, inspect the code and deploy or push to your GitHub repo.
