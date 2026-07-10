package com.mycompany.datium.modelo;

public class PersonalMedico {

    private int medicoId;
    private String nombre;
    private String identificacion;
    private String telefono;
    private String correo;
    private String especialidad;
    private int usuarioId;

    public PersonalMedico() {}

    public PersonalMedico(int medicoId, String nombre, String identificacion,
                          String telefono, String correo, 
                          String especialidad, int usuarioId) {
        this.medicoId = medicoId;
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.telefono = telefono;
        this.correo = correo;
        this.especialidad = especialidad;
        this.usuarioId = usuarioId;
    }

    public int getMedicoId() { return medicoId; }
    public void setMedicoId(int medicoId) { this.medicoId = medicoId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }


}