package giuliaciampa.U5_W3_D2.repositories;

import giuliaciampa.U5_W3_D2.entities.Dipendente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface DipendenteRepository extends JpaRepository<Dipendente, UUID> {
    boolean existsByUsername(String username);


    boolean existsByEmail(String email);

    Optional<Dipendente> findByEmail(String email);

    Optional<Dipendente> findByUsername(String username);
}
