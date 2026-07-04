# ADR-001: Start as a modular monolith

- Status: Accepted
- Date: 2026-07-02

## Context

RoadPulse needs a web API, classification logic, persistence, and a dashboard. A microservice architecture would add deployment, networking, observability, and consistency problems before the product flow is proven.

## Decision

Implement the backend as one Spring Boot application with separated packages for API, domain logic, and persistence.

## Alternatives

- Multiple microservices for ingestion, classification, and query
- Serverless functions for each endpoint

## Consequences

The first version is easier to run, test, and explain. Components can be extracted later if an independently scalable or deployable boundary becomes clear.
