package giuliaciampa.U5_W3_D2.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record CredentialsDTO(
        @Email(message = "inserisci il formato giusto")
        String email,
        @Size(min = 6, message = "La password deve avere almeno 6 caratteri")
        String password) {
}
