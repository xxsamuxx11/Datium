package com.mycompany.datium.modelo;

public class HistorialMedico {

    private int idHistorial;
    private String observaciones;
    private String resultados;
    private String informes;
    private int examenesId;
    private int pacienteId;

    public HistorialMedico() {}

    public HistorialMedico(int idHistorial, String observaciones, String resultados,
                           String informes, int examenesId, int pacienteId) {
        this.idHistorial = idHistorial;
        this.observaciones = observaciones;
        this.resultados = resultados;
        this.informes = informes;
        this.examenesId = examenesId;
        this.pacienteId = pacienteId;
    }

    public int getIdHistorial() { return idHistorial; }
    public void setIdHistorial(int idHistorial) { this.idHistorial = idHistorial; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getResultados() { return resultados; }
    public void setResultados(String resultados) { this.resultados = resultados; }

    public String getInformes() { return informes; }
    public void setInformes(String informes) { this.informes = informes; }

    public int getExamenesId() { return examenesId; }
    public void setExamenesId(int examenesId) { this.examenesId = examenesId; }

    public int getPacienteId() { return pacienteId; }
    public void setPacienteId(int pacienteId) { this.pacienteId = pacienteId; }
}