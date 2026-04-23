package edu.gestion.avisos.data.dto;

public class PeticionMovil extends PeticionAviso {
    private String idTerminal;
    private String version;

    public String getIdTerminal() {
        return idTerminal;
    }

    public void setIdTerminal(String idTerminal) {
        this.idTerminal = idTerminal;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}
