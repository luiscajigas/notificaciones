package edu.gestion.avisos.data.repository;

import edu.gestion.avisos.data.model.ComunicacionMovil;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovilRepositorio extends JpaRepository<ComunicacionMovil, Long> {
}
