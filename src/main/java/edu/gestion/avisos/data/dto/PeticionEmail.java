package edu.gestion.avisos.data.dto;

public class PeticionEmail extends PeticionAviso {
    private String asunto;
    private String direccionEmail;

    public String getAsunto() { return asunto; }
    public void setAsunto(String asunto) { this.asunto = asunto; }

    public String getDireccionEmail() { return direccionEmail; }
    public void setDireccionEmail(String direccionEmail) { this.direccionEmail = direccionEmail; }
}
