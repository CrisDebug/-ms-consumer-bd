package com.alertas.ms_alertas.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ALERTAS")
public class Alertas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "PACIENTE_ID", nullable = false)
    private Long pacienteId;

    @Column(name = "MENSAJE", nullable = false, length = 200)
    private String mensaje;

    @Column(name = "ESTADO", length = 20)
    private String estado;

    public Alertas() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}