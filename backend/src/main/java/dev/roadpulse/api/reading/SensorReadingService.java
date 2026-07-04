package dev.roadpulse.api.reading;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SensorReadingService {

    private final SensorReadingRepository repository;
    private final RoadAnomalyClassifier classifier;

    public SensorReadingService(
            SensorReadingRepository repository,
            RoadAnomalyClassifier classifier) {
        this.repository = repository;
        this.classifier = classifier;
    }

    @Transactional
    public SensorReadingResponse create(SensorReadingRequest request) {
        AnomalySeverity severity = classifier.classify(request.verticalAccelerationMps2());

        SensorReading reading = new SensorReading(
                request.deviceId(),
                request.journeyId(),
                request.recordedAt(),
                request.latitude(),
                request.longitude(),
                request.verticalAccelerationMps2(),
                request.speedKph(),
                severity);

        return SensorReadingResponse.from(repository.save(reading));
    }

    @Transactional(readOnly = true)
    public List<SensorReadingResponse> list(boolean anomaliesOnly) {
        List<SensorReading> readings = anomaliesOnly
                ? repository.findTop100BySeverityNotOrderByRecordedAtDesc(AnomalySeverity.NORMAL)
                : repository.findTop100ByOrderByRecordedAtDesc();

        return readings.stream()
                .map(SensorReadingResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ReadingSummaryResponse summary() {
        return new ReadingSummaryResponse(
                repository.count(),
                repository.countBySeverityNot(AnomalySeverity.NORMAL),
                repository.countBySeverity(AnomalySeverity.LOW),
                repository.countBySeverity(AnomalySeverity.MEDIUM),
                repository.countBySeverity(AnomalySeverity.HIGH));
    }
}
