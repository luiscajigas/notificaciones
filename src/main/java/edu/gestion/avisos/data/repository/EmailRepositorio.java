package edu.gestion.avisos.data.repository;

import edu.gestion.avisos.data.model.ComunicacionEmail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailRepositorio extends JpaRepository<ComunicacionEmail, Long> {
}
