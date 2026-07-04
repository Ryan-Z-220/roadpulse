package dev.roadpulse.api.reading;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/readings")
public class SensorReadingController {

    private final SensorReadingService service;

    public SensorReadingController(SensorReadingService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<SensorReadingResponse> create(
            @Valid @RequestBody SensorReadingRequest request) {
        SensorReadingResponse created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/v1/readings/" + created.id()))
                .body(created);
    }

    @GetMapping
    public List<SensorReadingResponse> list(
            @RequestParam(defaultValue = "false") boolean anomaliesOnly) {
        return service.list(anomaliesOnly);
    }

    @GetMapping("/summary")
    public ReadingSummaryResponse summary() {
        return service.summary();
    }
}
