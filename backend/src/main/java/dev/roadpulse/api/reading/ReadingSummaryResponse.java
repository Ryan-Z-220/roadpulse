package dev.roadpulse.api.reading;

public record ReadingSummaryResponse(
        long total,
        long anomalyCandidates,
        long low,
        long medium,
        long high) {
}
