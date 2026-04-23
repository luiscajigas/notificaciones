package edu.gestion.avisos.data.repository;

import edu.gestion.avisos.data.model.ComunicacionSms;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SmsRepositorio extends JpaRepository<ComunicacionSms, Long> {
}
