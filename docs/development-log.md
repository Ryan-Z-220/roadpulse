# RoadPulse Development Log

## Milestone 00 — Project foundation

### Goal

Create a small but complete product boundary and a repository that can grow into a mobile-to-cloud sensor monitoring system.

### What was implemented

- React + TypeScript dashboard skeleton
- Spring Boot REST API skeleton
- PostgreSQL persistence model
- Transparent road-anomaly candidate classifier
- Docker Compose environment
- Backend and frontend tests
- GitHub Actions CI definition

### Engineering decision

The project starts with one end-to-end vertical slice rather than separate unfinished services. The first successful flow is:

```text
Demo sensor reading -> REST API -> classification -> database -> dashboard
```

### Validation

- Backend classifier has boundary-value unit tests.
- Frontend severity presentation has a utility test.
- CI is configured to test the backend and test/build the frontend.

### AI-assisted development

AI tools were used to accelerate repository scaffolding and review the product boundary. The project deliberately retains transparent business rules, tests, and documentation so every generated suggestion can be inspected and verified.

### Next step

Run the stack locally, submit the first reading, and record any environment or integration problems before adding more features.

---

## Milestone template

### Goal

What useful behaviour should exist after this milestone?

### What I implemented

List concrete changes.

### What I learned

Explain new technical concepts in your own words.

### Problems encountered

Record symptoms, root cause, and the final fix.

### Engineering decision

What alternatives were considered and why was this approach selected?

### Validation

How was the behaviour tested?

### AI-assisted development

What did AI help with, what advice was rejected, and how was the result verified?

### Next step

Define the next smallest useful milestone.
