package giuliaciampa.U5_W3_D2.DTO;

import giuliaciampa.U5_W3_D2.entities.StatoViaggio;
import jakarta.validation.constraints.NotNull;

public record StatoViaggioDTO(
        @NotNull(message = "Lo stato è obbligatorio")
        StatoViaggio stato) {
}
