package dev.roadpulse.api.reading;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RoadAnomalyClassifierTest {

    private final RoadAnomalyClassifier classifier = new RoadAnomalyClassifier();

    @Test
    void classifiesNormalValuesBelowLowThreshold() {
        assertEquals(AnomalySeverity.NORMAL, classifier.classify(2.99));
    }

    @Test
    void classifiesLowAtBoundary() {
        assertEquals(AnomalySeverity.LOW, classifier.classify(3.0));
    }

    @Test
    void classifiesMediumAtBoundary() {
        assertEquals(AnomalySeverity.MEDIUM, classifier.classify(-5.0));
    }

    @Test
    void classifiesHighAtBoundary() {
        assertEquals(AnomalySeverity.HIGH, classifier.classify(8.0));
    }
}
