package com.mycompany.datium.modelo;

import java.time.LocalDate;

public class Informes {

    private int idInforme;
    private LocalDate fecha;
    private String contenido;
    private int historialId;

    public Informes() {}

    public Informes(int idInforme, LocalDate fecha, String contenido, int historialId) {
        this.idInforme = idInforme;
        this.fecha = fecha;
        this.contenido = contenido;
        this.historialId = historialId;
    }

    public int getIdInforme() { return idInforme; }
    public void setIdInforme(int idInforme) { this.idInforme = idInforme; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public int getHistorialId() { return historialId; }
    public void setHistorialId(int historialId) { this.historialId = historialId; }
}
