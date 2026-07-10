package com.mycompany.datium.modelo;

import java.time.LocalDateTime;

public class Resultados {

    private int idInforme;
    private String tipoExamen;
    private LocalDateTime fecha;
    private String contenido;
    private int historialId;

    public Resultados() {}

    public Resultados(int idInforme, String tipoExamen, LocalDateTime fecha,
                      String contenido, int historialId) {
        this.idInforme = idInforme;
        this.tipoExamen = tipoExamen;
        this.fecha = fecha;
        this.contenido = contenido;
        this.historialId = historialId;
    }

    public int getIdInforme() { return idInforme; }
    public void setIdInforme(int idInforme) { this.idInforme = idInforme; }

    public String getTipoExamen() { return tipoExamen; }
    public void setTipoExamen(String tipoExamen) { this.tipoExamen = tipoExamen; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public int getHistorialId() { return historialId; }
    public void setHistorialId(int historialId) { this.historialId = historialId; }
}