package com.clinica.modelos;

import java.sql.Date;
import java.sql.Time;

public class Cita {
    private int id;
    private int pacienteId;
    private Date fecha;
    private Time hora;
    private String estado;

    public Cita() {}

    // getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getPacienteId() { return pacienteId; }
    public void setPacienteId(int pacienteId) { this.pacienteId = pacienteId; }
    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
    public Time getHora() { return hora; }
    public void setHora(Time hora) { this.hora = hora; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
