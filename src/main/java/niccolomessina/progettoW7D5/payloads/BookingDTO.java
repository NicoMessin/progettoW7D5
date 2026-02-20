package niccolomessina.progettoW7D5.payloads;

import jakarta.validation.constraints.Min;

public record BookingDTO(
        @Min(value = 1, message = "Seats must be at least 1")
        int seats
) {}