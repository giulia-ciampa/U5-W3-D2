package giuliaciampa.U5_W3_D2.repositories;

import giuliaciampa.U5_W3_D2.entities.Viaggio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.UUID;

@Repository
public interface ViaggioRepository extends JpaRepository<Viaggio, UUID> {
    boolean existsByData(LocalDate data);
}
