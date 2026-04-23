package edu.gestion.avisos.data.repository;

import edu.gestion.avisos.data.model.Comunicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ComunicacionRepositorio extends JpaRepository<Comunicacion, Long> {
    Optional<Comunicacion> findByIdentificador(String identificador);
}
