package giuliaciampa.U5_W3_D2.DTO;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorsWithListDTO(String message, LocalDateTime time, List<String> errorsList) {
}
