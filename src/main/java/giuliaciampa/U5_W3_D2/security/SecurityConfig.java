package giuliaciampa.U5_W3_D2.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity


public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {


        //Per tutte le richieste che hanno /qualsiasi cosa, disabilita il 401
        httpSecurity.authorizeHttpRequests(req -> req.requestMatchers("/**").permitAll());

        //disabilita il modulo di login predefinito di Spring Security
        httpSecurity.formLogin(formLogin -> formLogin.disable());

        //disabilita le sessioni perché non ci servono
        httpSecurity.sessionManagement(sessions -> sessions.sessionCreationPolicy(SessionCreationPolicy.STATELESS));


        //disabilitare la protezione CSRF (Cross-Site Request Forgery).
        //Quando usi i Token JWT, Il client invia il token nell'header Authorization,
        //l'attacco CSRF è tecnicamente molto più difficile (o impossibile) da eseguire
        httpSecurity.csrf(csrf -> csrf.disable());

        return httpSecurity.build();
    }

    @Bean
    public PasswordEncoder getBCrypt() {
        return new BCryptPasswordEncoder(12);
    }
}
