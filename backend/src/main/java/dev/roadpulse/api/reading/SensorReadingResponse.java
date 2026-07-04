package dev.roadpulse.api.reading;

import java.time.Instant;
import java.util.UUID;

public record SensorReadingResponse(
        UUID id,
        String deviceId,
        String journeyId,
        Instant recordedAt,
        double latitude,
        double longitude,
        double verticalAccelerationMps2,
        Double speedKph,
        AnomalySeverity severity,
        boolean anomalyCandidate,
        Instant createdAt) {

    public static SensorReadingResponse from(SensorReading reading) {
        return new SensorReadingResponse(
                reading.getId(),
                reading.getDeviceId(),
                reading.getJourneyId(),
                reading.getRecordedAt(),
                reading.getLatitude(),
                reading.getLongitude(),
                reading.getVerticalAccelerationMps2(),
                reading.getSpeedKph(),
                reading.getSeverity(),
                reading.getSeverity() != AnomalySeverity.NORMAL,
                reading.getCreatedAt());
    }
}
