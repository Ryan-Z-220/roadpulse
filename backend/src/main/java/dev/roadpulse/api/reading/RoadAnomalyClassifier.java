package dev.roadpulse.api.reading;

import org.springframework.stereotype.Component;

@Component
public class RoadAnomalyClassifier {

    static final double LOW_THRESHOLD_MPS2 = 3.0;
    static final double MEDIUM_THRESHOLD_MPS2 = 5.0;
    static final double HIGH_THRESHOLD_MPS2 = 8.0;

    public AnomalySeverity classify(double verticalAccelerationMps2) {
        double magnitude = Math.abs(verticalAccelerationMps2);

        if (magnitude >= HIGH_THRESHOLD_MPS2) {
            return AnomalySeverity.HIGH;
        }
        if (magnitude >= MEDIUM_THRESHOLD_MPS2) {
            return AnomalySeverity.MEDIUM;
        }
        if (magnitude >= LOW_THRESHOLD_MPS2) {
            return AnomalySeverity.LOW;
        }
        return AnomalySeverity.NORMAL;
    }
}
