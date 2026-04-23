package edu.gestion.avisos.data.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "avisos_sms")
public class ComunicacionSms extends Comunicacion {

    @Column(nullable = false)
    private String numeroCelular;

    @Column(nullable = false)
    private String empresaTelefonia;

    @Override
    public void procesarEnvio() {
        System.out.println("Enviando SMS a " + numeroCelular + " via " + empresaTelefonia);
    }

    public String getNumeroCelular() {
        return numeroCelular;
    }

    public void setNumeroCelular(String numeroCelular) {
        this.numeroCelular = numeroCelular;
    }

    public String getEmpresaTelefonia() {
        return empresaTelefonia;
    }

    public void setEmpresaTelefonia(String empresaTelefonia) {
        this.empresaTelefonia = empresaTelefonia;
    }
}
