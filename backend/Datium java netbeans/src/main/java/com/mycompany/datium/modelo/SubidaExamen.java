package com.mycompany.datium.modelo;

import java.time.LocalDate;

public class SubidaExamen {

    private int idSubidaExamen;
    private String tipoExamen;
    private LocalDate fecha;
    private int medicoId;

    public SubidaExamen() {}

    public SubidaExamen(int idSubidaExamen, String tipoExamen, LocalDate fecha, int medicoId) {
        this.idSubidaExamen = idSubidaExamen;
        this.tipoExamen = tipoExamen;
        this.fecha = fecha;
        this.medicoId = medicoId;
    }

    public int getIdSubidaExamen() { return idSubidaExamen; }
    public void setIdSubidaExamen(int idSubidaExamen) { this.idSubidaExamen = idSubidaExamen; }

    public String getTipoExamen() { return tipoExamen; }
    public void setTipoExamen(String tipoExamen) { this.tipoExamen = tipoExamen; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public int getMedicoId() { return medicoId; }
    public void setMedicoId(int medicoId) { this.medicoId = medicoId; }
}