# ADR-002: Use transparent prototype thresholds

- Status: Accepted
- Date: 2026-07-02

## Context

The project does not yet have a labelled dataset covering different phones, mounting positions, vehicles, speeds, and road surfaces.

## Decision

Use explicit vertical-acceleration thresholds to classify anomaly candidates as LOW, MEDIUM, or HIGH. Label them as prototype thresholds that require calibration.

## Alternatives

- Train a machine-learning classifier immediately
- Present raw values without classification

## Consequences

The behaviour is explainable and easy to test, but it must not be presented as validated pothole detection. A future labelled dataset can replace or calibrate the rule.
