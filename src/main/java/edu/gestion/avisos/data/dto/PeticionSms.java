package edu.gestion.avisos.data.dto;

public class PeticionSms extends PeticionAviso {
    private String celular;
    private String operador;

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }
}
