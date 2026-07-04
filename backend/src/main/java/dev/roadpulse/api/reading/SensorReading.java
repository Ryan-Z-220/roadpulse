package dev.roadpulse.api.reading;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "sensor_readings",
        indexes = {
            @Index(name = "idx_sensor_readings_recorded_at", columnList = "recorded_at"),
            @Index(name = "idx_sensor_readings_journey_id", columnList = "journey_id"),
            @Index(name = "idx_sensor_readings_severity", columnList = "severity")
        })
public class SensorReading {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "device_id", nullable = false, length = 100)
    private String deviceId;

    @Column(name = "journey_id", nullable = false, length = 100)
    private String journeyId;

    @Column(name = "recorded_at", nullable = false)
    private Instant recordedAt;

    @Column(nullable = false)
    private double latitude;

    @Column(nullable = false)
    private double longitude;

    @Column(name = "vertical_acceleration_mps2", nullable = false)
    private double verticalAccelerationMps2;

    @Column(name = "speed_kph")
    private Double speedKph;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AnomalySeverity severity;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected SensorReading() {
        // Required by JPA.
    }

    public SensorReading(
            String deviceId,
            String journeyId,
            Instant recordedAt,
            double latitude,
            double longitude,
            double verticalAccelerationMps2,
            Double speedKph,
            AnomalySeverity severity) {
        this.deviceId = deviceId;
        this.journeyId = journeyId;
        this.recordedAt = recordedAt;
        this.latitude = latitude;
        this.longitude = longitude;
        this.verticalAccelerationMps2 = verticalAccelerationMps2;
        this.speedKph = speedKph;
        this.severity = severity;
        this.createdAt = Instant.now();
    }

    public UUID getId() { return id; }
    public String getDeviceId() { return deviceId; }
    public String getJourneyId() { return journeyId; }
    public Instant getRecordedAt() { return recordedAt; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public double getVerticalAccelerationMps2() { return verticalAccelerationMps2; }
    public Double getSpeedKph() { return speedKph; }
    public AnomalySeverity getSeverity() { return severity; }
    public Instant getCreatedAt() { return createdAt; }
}
