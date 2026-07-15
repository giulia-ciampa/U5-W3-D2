package giuliaciampa.U5_W3_D2.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@ToString
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "dipendenti")

public class Dipendente implements UserDetails {

    //ATTRIBUTI
    @Id
    @GeneratedValue
    private UUID id;

    @Column(unique = true, nullable = false, length = 20)
    private String username;

    @Column(length = 20, nullable = false)
    private String nome;

    @Column(length = 20, nullable = false)
    private String cognome;

    @Column(length = 40, nullable = false, unique = true)
    private String email;

    @Column(name = "immagine_profilo")
    private String imgProfilo;

    @Column(name = "password")
    @JsonIgnore
    private String password;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Ruolo ruolo;


    //COSTRUTTORE
    public Dipendente(String username, String nome, String cognome, String email, String imgProfilo, String password) {
        this.username = username;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.password = password;
        this.ruolo = Ruolo.USER;

        if (imgProfilo == null || imgProfilo.isBlank()) {
            this.imgProfilo = "https://ui-avatars.com/api/?name=" + nome + "+" + cognome;
        } else {
            this.imgProfilo = imgProfilo;
        }
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(this.ruolo.name()));
    }
}

