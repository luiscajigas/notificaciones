package edu.gestion.avisos.data.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "avisos_moviles")
public class ComunicacionMovil extends Comunicacion {

    @Column(nullable = false)
    private String idDispositivo;

    @Column(nullable = false)
    private String versionApp;

    @Override
    public void procesarEnvio() {
        System.out.println("Notificando app en dispositivo: " + idDispositivo);
    }

    public String getIdDispositivo() {
        return idDispositivo;
    }

    public void setIdDispositivo(String idDispositivo) {
        this.idDispositivo = idDispositivo;
    }

    public String getVersionApp() {
        return versionApp;
    }

    public void setVersionApp(String versionApp) {
        this.versionApp = versionApp;
    }
}
