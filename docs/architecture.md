# RoadPulse Architecture

## Product boundary

RoadPulse V0.1 accepts mobile or simulated motion readings and highlights unusual vertical acceleration for human review. It does not perform safety certification or definitive pothole detection.

## Components

### Sensor source

The initial source is the dashboard demo generator. A later milestone will connect the existing Bus Jerk React Native application. Every source must send the same versioned JSON contract.

### Spring Boot API

Responsibilities:

- Validate incoming readings
- Apply transparent prototype classification rules
- Persist readings
- Expose query and summary endpoints
- Later: deduplicate uploads, accept batches, and publish SSE events

### PostgreSQL

Stores readings and their derived classifications. V0.1 uses one table to keep the first vertical slice understandable. Journey and location aggregation will be separated later.

### React dashboard

Responsibilities:

- Display summary metrics
- List readings
- Filter normal readings or anomaly candidates
- Generate demonstrative input without requiring a phone
- Later: show journey charts, map clusters, and live SSE updates

## Data flow

```mermaid
sequenceDiagram
    participant Source as Sensor source
    participant API as Spring Boot API
    participant Rule as Classifier
    participant DB as PostgreSQL
    participant UI as React dashboard

    Source->>API: POST /api/v1/readings
    API->>API: Validate request
    API->>Rule: classify(verticalAcceleration)
    Rule-->>API: NORMAL / LOW / MEDIUM / HIGH
    API->>DB: Persist reading
    API-->>Source: 201 Created
    UI->>API: GET /api/v1/readings
    API->>DB: Query readings
    DB-->>API: Results
    API-->>UI: JSON response
```

## API contract

### POST `/api/v1/readings`

Accepts one processed sensor reading. The mobile application will later batch readings, but a single-reading endpoint is easier to validate first.

### GET `/api/v1/readings?anomaliesOnly=true`

Returns newest readings first. `anomaliesOnly` defaults to `false`.

### GET `/api/v1/readings/summary`

Returns total readings and counts grouped by prototype severity.

## Quality attributes

- **Explainability:** classification thresholds are visible and tested.
- **Reproducibility:** Docker Compose describes the service environment.
- **Testability:** classification is a pure Java component with unit tests.
- **Maintainability:** API, domain logic, persistence, and UI concerns are separated.
- **Extensibility:** the sensor source is represented by `deviceId` rather than tied to one phone model.

## Known limitations

- Phone orientation and gravity removal are assumed to be handled before upload.
- Thresholds are not calibrated against a labelled road dataset.
- No authentication or authorisation exists in V0.1.
- No upload deduplication exists yet.
- Dashboard updates through REST refresh rather than SSE.
