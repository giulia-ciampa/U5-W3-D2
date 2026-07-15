package giuliaciampa.U5_W3_D2.controllers;

import giuliaciampa.U5_W3_D2.DTO.CredentialsDTO;
import giuliaciampa.U5_W3_D2.DTO.CredentialsResponseDTO;
import giuliaciampa.U5_W3_D2.DTO.DipendenteRequestDTO;
import giuliaciampa.U5_W3_D2.DTO.DipendenteResponseDTO;
import giuliaciampa.U5_W3_D2.exceptions.ValidationException;
import giuliaciampa.U5_W3_D2.services.AuthService;
import giuliaciampa.U5_W3_D2.services.DipendenteService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")

public class AuthController {
    private final AuthService authService;
    private final DipendenteService dipendenteService;

    public AuthController(AuthService authService, DipendenteService dipendenteService) {
        this.authService = authService;
        this.dipendenteService = dipendenteService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public DipendenteResponseDTO saveNewDipendente(@RequestBody @Validated DipendenteRequestDTO payload, BindingResult validationResult) {
        if (validationResult.hasErrors()) {

            List<String> errorsList = validationResult.getFieldErrors().stream().map(fieldError -> fieldError.getDefaultMessage()).toList();

            throw new ValidationException(errorsList);

        }

        return this.dipendenteService.saveNewDipendente(payload);
    }

    @PostMapping("/login")
    public CredentialsResponseDTO login(@RequestBody @Validated CredentialsDTO payload) {
        return new CredentialsResponseDTO(this.authService.checkCredentialAndGenerateToken(payload));
    }

}
