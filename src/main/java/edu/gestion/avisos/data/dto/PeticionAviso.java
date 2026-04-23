package edu.gestion.avisos.data.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import edu.gestion.avisos.data.model.enums.SituacionAviso;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "modalidad"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = PeticionEmail.class, name = "CORREO"),
    @JsonSubTypes.Type(value = PeticionSms.class, name = "SMS"),
    @JsonSubTypes.Type(value = PeticionMovil.class, name = "MOVIL")
})
public abstract class PeticionAviso {
    private String identificador;
    private String destinatario;
    private String contenido;
    private SituacionAviso tipoEvento;

    public String getIdentificador() { return identificador; }
    public void setIdentificador(String identificador) { this.identificador = identificador; }

    public String getDestinatario() { return destinatario; }
    public void setDestinatario(String destinatario) { this.destinatario = destinatario; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public SituacionAviso getTipoEvento() { return tipoEvento; }
    public void setTipoEvento(SituacionAviso tipoEvento) { this.tipoEvento = tipoEvento; }
}
