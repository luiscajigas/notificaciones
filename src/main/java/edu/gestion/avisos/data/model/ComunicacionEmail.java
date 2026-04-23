package edu.gestion.avisos.data.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "avisos_correo")
public class ComunicacionEmail extends Comunicacion {

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String correoDestino;

    @Override
    public void procesarEnvio() {
        System.out.println("Procesando email: " + titulo + " para " + correoDestino);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCorreoDestino() {
        return correoDestino;
    }

    public void setCorreoDestino(String correoDestino) {
        this.correoDestino = correoDestino;
    }
}
