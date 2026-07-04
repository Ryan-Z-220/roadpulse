package dev.roadpulse.api.reading;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorReadingRepository extends JpaRepository<SensorReading, UUID> {

    List<SensorReading> findTop100ByOrderByRecordedAtDesc();

    List<SensorReading> findTop100BySeverityNotOrderByRecordedAtDesc(AnomalySeverity severity);

    long countBySeverity(AnomalySeverity severity);

    long countBySeverityNot(AnomalySeverity severity);
}
