#!/usr/bin/env sh
set -eu

curl -X POST http://localhost:8080/api/v1/readings \
  -H "Content-Type: application/json" \
  -d "{\"deviceId\":\"shell-demo\",\"journeyId\":\"auckland-demo-journey\",\"recordedAt\":\"$(date -u +%Y-%m-%dT%H:%M:%SZ)\",\"latitude\":-36.8485,\"longitude\":174.7633,\"verticalAccelerationMps2\":8.7,\"speedKph\":42.0}"
