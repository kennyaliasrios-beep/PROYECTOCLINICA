package com.clinica.modelos;

import java.sql.Timestamp;

public class Resultado {
    private int id;
    private int examenId;
    private String descripcion;
    private byte[] archivoPdf;
    private Timestamp fecha;

    public Resultado() {}

    // getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getExamenId() { return examenId; }
    public void setExamenId(int examenId) { this.examenId = examenId; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public byte[] getArchivoPdf() { return archivoPdf; }
    public void setArchivoPdf(byte[] archivoPdf) { this.archivoPdf = archivoPdf; }
    public Timestamp getFecha() { return fecha; }
    public void setFecha(Timestamp fecha) { this.fecha = fecha; }
}
