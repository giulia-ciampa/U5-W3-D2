package giuliaciampa.U5_W3_D2.services;

import giuliaciampa.U5_W3_D2.DTO.CredentialsDTO;
import giuliaciampa.U5_W3_D2.entities.Dipendente;
import giuliaciampa.U5_W3_D2.exceptions.UnauthorizedException;
import giuliaciampa.U5_W3_D2.security.JWTTools;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final DipendenteService dipendenteService;
    private final JWTTools JWTTools;
    private final PasswordEncoder bcrypt;

    public AuthService(DipendenteService dipendenteService, JWTTools jwtTools, PasswordEncoder bcrypt) {
        this.dipendenteService = dipendenteService;
        this.JWTTools = jwtTools;
        this.bcrypt = bcrypt;
    }

    //metto che torna una stringa perché deve generare il token
    public String checkCredentialAndGenerateToken(CredentialsDTO payload) {

        //controllo se esiste un dipendente con quello username
        Dipendente dipendenteTrovato = this.dipendenteService.findByEmail(payload.email());

        if (this.bcrypt.matches(payload.password(), dipendenteTrovato.getPassword())) {
            return this.JWTTools.generateToken(dipendenteTrovato);
        } else {
            throw new UnauthorizedException("Credenziali sbagliate");
        }


    }


}

