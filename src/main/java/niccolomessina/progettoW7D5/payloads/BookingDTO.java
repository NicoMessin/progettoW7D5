package niccolomessina.progettoW7D5.payloads;

import jakarta.validation.constraints.Min;

public record BookingDTO(
        @Min(value = 1, message = "Numero posti deve essere almeno 1")
        int numeroPosti
) {}
