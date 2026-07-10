
package com.mycompany.datium.modelo;

public class paciente {
    private int idPaciente;
    private String nombre;
    private int identificacion;
    private String tipoIdentificacion;
    private String direccion;
    private String telefono;
    private String correo;
    private int usuarioId;
    
    public paciente() {}

    public paciente (int idPaciente, String nombre, int identificacion, String tipoIdentificacion,
            String direccion, String telefono, String correo, int usuarioId) {
        this.idPaciente = idPaciente;
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.tipoIdentificacion = tipoIdentificacion;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.usuarioId = usuarioId;
    }
    
    public int getIdPaciente() { return idPaciente; }
    public void setIdPaciente(int id) { this.idPaciente = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getIdentificacion() { return identificacion; }
    public void setIdentificacion(int identificacion) { this.identificacion = identificacion; }

    public String getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(String tipo) { this.tipoIdentificacion = tipo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
    
}
