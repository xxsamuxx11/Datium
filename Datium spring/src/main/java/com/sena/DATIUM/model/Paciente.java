package com.sena.DATIUM.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad que representa la tabla paciente en la base de datos.
 * Permite a Spring Boot leer y gestionar los pacientes del sistema.
 */
@Entity
@Table(name = "paciente")
public class Paciente {

    // Identificador único del paciente
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_paciente")
    private int idPaciente;

    // Nombre completo del paciente
    @Column(name = "nombre")
    private String nombre;

    // Número de identificación del paciente
    @Column(name = "identificacion")
    private int identificacion;

    // Tipo de identificación del paciente
    @Column(name = "tipo_identificacion")
    private String tipoIdentificacion;

    // Dirección del paciente
    @Column(name = "direccion")
    private String direccion;

    // Teléfono del paciente
    @Column(name = "telefono")
    private String telefono;

    // ID del usuario vinculado al paciente
    @Column(name = "usuario_id")
    private int usuarioId;

    // Correo electrónico del paciente
    @Column(name = "correo")
    private String correo;

    // Constructor vacío requerido por JPA
    public Paciente() {}

    // Getters y Setters
    public int getIdPaciente() { return idPaciente; }
    public void setIdPaciente(int idPaciente) { this.idPaciente = idPaciente; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getIdentificacion() { return identificacion; }
    public void setIdentificacion(int identificacion) { this.identificacion = identificacion; }

    public String getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}