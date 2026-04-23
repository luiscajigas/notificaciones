package edu.gestion.avisos.data.model;

import edu.gestion.avisos.data.model.enums.SituacionAviso;
import edu.gestion.avisos.data.model.enums.EstadoComunicacion;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "avisos_base")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Comunicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String identificador;

    @Column(nullable = false)
    private String destinatario;

    @Column(nullable = false, length = 1000)
    private String contenido;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoComunicacion estadoAviso;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SituacionAviso tipoEvento;

    public abstract void procesarEnvio();

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public EstadoComunicacion getEstadoAviso() {
        return estadoAviso;
    }

    public void setEstadoAviso(EstadoComunicacion estadoAviso) {
        this.estadoAviso = estadoAviso;
    }

    public SituacionAviso getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(SituacionAviso tipoEvento) {
        this.tipoEvento = tipoEvento;
    }
}
