# Comparateur d'Assurances Maladie Suisse

A small full-stack demo application that lets you filter and compare Swiss health
insurance plans side by side — built as a **personal portfolio project** by
[Hakim Chaabani (HDev)](https://hakimdev.ch) to showcase Angular + Spring Boot skills.

> **Disclaimer — please read.** This is a personal portfolio/demo project. All
> insurers, plans, premiums and coverage descriptions in this app are **entirely
> fictional sample data**, generated for demonstration purposes only. The app is
> **not connected to any real insurer**, does not reflect real premiums or
> offers, and **must not be used to make actual insurance decisions**. It was
> not built for, or deployed to, any real client — it exists purely to
> demonstrate full-stack development skills.

## What it does

- Filter insurance plans by **canton** (GE, VD, ZH, BE), **type** (basic/LAMal
  or supplementary/LCA) and **deductible (franchise) range**.
- Browse results as cards showing insurer, monthly premium, deductible and a
  short coverage description.
- Select 2–3 plans with a checkbox and view them **side by side in a
  comparison table**, with the cheapest premium highlighted.
- Backend seeds itself with ~20 fictional plans across 5 fictional insurers on
  every startup — no external database setup required.

## Tech stack

**Backend**
- Java 17, Spring Boot 3 (Web, Data JPA, Validation)
- H2 in-memory database (`ddl-auto=update`, reseeded on every restart)
- REST API, JPA `Specification`-based dynamic filtering
- JUnit 5 + Spring Boot Test (service-layer and controller/integration tests)

**Frontend**
- Angular 17 (standalone components, no NgModules)
- TypeScript, RxJS, Angular `HttpClient`
- Plain CSS (no UI framework dependency)

## Project structure

```
comparateur-assurance-maladie/
├── backend/   Spring Boot REST API (Java 17, Maven)
└── frontend/  Angular 17 single-page app
```

## Running it locally

### Prerequisites
- Java 17+
- Node.js 18+ and npm

### 1. Backend (Spring Boot API on port 8080)

```bash
cd backend
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080/api`. The H2 database is
in-memory and reseeded with sample data every time the app starts. A basic H2
web console is available at `http://localhost:8080/h2-console` (JDBC URL:
`jdbc:h2:mem:assurancedb`, user `sa`, empty password) for local debugging.

To run the backend test suite:

```bash
cd backend
./mvnw test
```

### 2. Frontend (Angular dev server on port 4200)

In a separate terminal:

```bash
cd frontend
npm install
npm start
```

Then open `http://localhost:4200` in your browser. The frontend expects the
backend API to be running at `http://localhost:8080/api` (see
`frontend/src/environments/environment.ts`).

## API overview

| Method | Endpoint                                   | Description                                    |
|--------|---------------------------------------------|------------------------------------------------|
| GET    | `/api/plans`                                | List plans, optional filters: `canton`, `type`, `minDeductible`, `maxDeductible` |
| GET    | `/api/plans/{id}`                           | Get a single plan's details                     |
| GET    | `/api/plans/compare?ids=1,2,3`              | Compare 2–3 plans by id, side by side           |
| GET    | `/api/metadata/cantons`                     | List of supported canton codes                  |
| GET    | `/api/metadata/plan-types`                  | List of supported plan types                     |

## Features implemented

- Dynamic, combinable filtering (canton / type / deductible range) via JPA Specifications
- Plan comparison (2–3 plans) with a dedicated comparison endpoint and UI
- Startup data seeding with realistic-looking, clearly fictional sample data
- Centralized REST error handling (404 / 400 with structured JSON responses)
- CORS configured for local frontend/backend development
- Automated backend tests covering filtering logic and API behavior

## License

MIT — see [LICENSE](LICENSE). Copyright (c) 2026 Hakim Chaabani.
