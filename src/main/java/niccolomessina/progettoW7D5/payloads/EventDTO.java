package niccolomessina.progettoW7D5.payloads;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EventDTO(
        @NotBlank(message = "Titolo obbligatorio") String titolo,
        @NotBlank(message = "Descrizione obbligatoria") String descrizione,
        @NotNull(message = "Data obbligatoria") LocalDate data,
        @NotBlank(message = "Luogo obbligatorio") String luogo,
        @Min(value = 1, message = "Max ingressi deve essere almeno 1") int maxIngressi
) {}