package dev.roadpulse.api.reading;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.time.Instant;

public record SensorReadingRequest(
        @NotBlank @Size(max = 100) String deviceId,
        @NotBlank @Size(max = 100) String journeyId,
        @NotNull Instant recordedAt,
        @NotNull @DecimalMin("-90.0") @DecimalMax("90.0") Double latitude,
        @NotNull @DecimalMin("-180.0") @DecimalMax("180.0") Double longitude,
        @NotNull @DecimalMin("-100.0") @DecimalMax("100.0") Double verticalAccelerationMps2,
        @PositiveOrZero Double speedKph) {
}
