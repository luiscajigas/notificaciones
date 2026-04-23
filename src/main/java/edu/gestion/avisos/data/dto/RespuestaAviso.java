package edu.gestion.avisos.data.dto;

import edu.gestion.avisos.data.model.enums.SituacionAviso;
import edu.gestion.avisos.data.model.enums.EstadoComunicacion;
import java.time.LocalDateTime;

public class RespuestaAviso {
    private Long id;
    private String identificador;
    private String destinatario;
    private String contenido;
    private LocalDateTime fecha;
    private EstadoComunicacion estado;
    private SituacionAviso situacion;
    private String medio;
    private String infoAdicional;

    public RespuestaAviso() {
    }

    public RespuestaAviso(Long id, String identificador, String destinatario, String contenido,
            LocalDateTime fecha, EstadoComunicacion estado, SituacionAviso situacion,
            String medio, String infoAdicional) {
        this.id = id;
        this.identificador = identificador;
        this.destinatario = destinatario;
        this.contenido = contenido;
        this.fecha = fecha;
        this.estado = estado;
        this.situacion = situacion;
        this.medio = medio;
        this.infoAdicional = infoAdicional;
    }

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

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public EstadoComunicacion getEstado() {
        return estado;
    }

    public void setEstado(EstadoComunicacion estado) {
        this.estado = estado;
    }

    public SituacionAviso getSituacion() {
        return situacion;
    }

    public void setSituacion(SituacionAviso situacion) {
        this.situacion = situacion;
    }

    public String getMedio() {
        return medio;
    }

    public void setMedio(String medio) {
        this.medio = medio;
    }

    public String getInfoAdicional() {
        return infoAdicional;
    }

    public void setInfoAdicional(String infoAdicional) {
        this.infoAdicional = infoAdicional;
    }
}
