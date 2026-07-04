# RoadPulse

**A road anomaly monitoring demo designed for near-real-time mobile sensor data.**

RoadPulse turns vertical acceleration and GPS readings into reviewable road-anomaly candidates. It is designed as a portfolio-scale engineering project rather than a production road-safety system.

> The prototype detects unusual motion events. It does not independently confirm potholes, assign fault, or make safety-compliance decisions.

## V0.1 goal

A user can submit a simulated sensor reading, have the Spring Boot backend classify and persist it, and view/filter the result in a React + TypeScript dashboard.

```mermaid
flowchart LR
    A[Mobile app or simulator] -->|HTTP JSON| B[Spring Boot API]
    B --> C[Prototype anomaly classifier]
    C --> D[(PostgreSQL)]
    B -->|REST now; SSE planned| E[React + TypeScript dashboard]
```

## Tech stack

- React 19 + TypeScript + Vite
- Java 21 + Spring Boot 4
- PostgreSQL
- Docker Compose
- JUnit + Vitest
- GitHub Actions

## Current features

- Submit a sensor reading through `POST /api/v1/readings`
- Classify readings using transparent prototype thresholds
- Persist readings in PostgreSQL
- List all readings or anomaly candidates only
- Show summary metrics in the dashboard
- Generate demo readings from the browser
- Backend unit tests and frontend utility tests
- CI workflow for backend tests and frontend test/build
- Docker Compose stack for database, API, and dashboard

## Prototype classification

The API receives **processed vertical linear acceleration** in metres per second squared. The first thresholds are intentionally simple and require later calibration:

| Absolute vertical acceleration | Classification |
|---:|---|
| `< 3.0 m/s²` | Normal |
| `3.0–4.99 m/s²` | Low anomaly candidate |
| `5.0–7.99 m/s²` | Medium anomaly candidate |
| `>= 8.0 m/s²` | High anomaly candidate |

Phone orientation, mounting, suspension, speed, road features, and sensor quality can all affect the reading.

## Run with Docker

Prerequisite: Docker Desktop with Docker Compose.

```bash
cp .env.example .env
# Windows PowerShell: Copy-Item .env.example .env
docker compose up --build
```

Open:

- Dashboard: `http://localhost:3000`
- API: `http://localhost:8080/api/v1/readings`
- API health: `http://localhost:8080/actuator/health`

Stop the stack:

```bash
docker compose down
```

Remove the local database volume as well:

```bash
docker compose down -v
```

## Run services locally

### Backend

Requirements: Java 21 and Maven 3.9+.

```bash
cd backend
mvn spring-boot:run
```

The default local database connection expects PostgreSQL on `localhost:5432`. The easiest option is to start only the database with Docker:

```bash
docker compose up db
```

### Frontend

Requirements: Node.js 22+.

```bash
cd frontend
npm install
npm run dev
```

The Vite development server opens on `http://localhost:5173` and calls the API at `http://localhost:8080` by default.

## API example

```bash
curl -X POST http://localhost:8080/api/v1/readings \
  -H "Content-Type: application/json" \
  -d '{
    "deviceId": "phone-demo-01",
    "journeyId": "journey-demo-01",
    "recordedAt": "2026-07-02T03:30:00Z",
    "latitude": -36.8485,
    "longitude": 174.7633,
    "verticalAccelerationMps2": 8.7,
    "speedKph": 42.0
  }'
```

## Repository structure

```text
roadpulse/
├── backend/                 Spring Boot REST API
├── frontend/                React + TypeScript dashboard
├── docs/
│   ├── architecture.md
│   ├── development-log.md
│   └── decisions/           Architecture Decision Records
├── .github/workflows/ci.yml
├── compose.yaml
└── README.md
```

## Roadmap

1. Complete first end-to-end sensor-reading flow
2. Add journey-level grouping and charts
3. Add idempotency keys and batch upload
4. Add Server-Sent Events for near-real-time dashboard updates
5. Connect the existing Bus Jerk mobile app
6. Add map clustering and repeated-location aggregation
7. Deploy the stack to a cloud environment

## Documentation

- [Architecture](docs/architecture.md)
- [Development log](docs/development-log.md)
- [First-session checklist](docs/first-session-checklist.md)
- [ADR-001: Start as a modular monolith](docs/decisions/ADR-001-modular-monolith.md)
- [ADR-002: Use transparent prototype thresholds](docs/decisions/ADR-002-prototype-thresholds.md)

## Licence

Portfolio and educational use. Add a licence before accepting external contributions.
