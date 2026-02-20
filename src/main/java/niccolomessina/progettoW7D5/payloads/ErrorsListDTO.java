package niccolomessina.progettoW7D5.payloads;

import java.util.List;

public record ErrorsListDTO (String error, List<String> errorsList) {
}
