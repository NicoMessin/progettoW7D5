package niccolomessina.progettoW7D5.payloads;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record EventDTO(
        @NotBlank String title,
        @NotBlank String description,
        @NotNull LocalDateTime dateTime,
        @NotBlank String location,
        @Min(1) int totalSeats
) {}