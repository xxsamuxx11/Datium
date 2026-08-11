package com.sena.DATIUM.controller;

// Importa la entidad Paciente.
import com.sena.DATIUM.model.Paciente;

// Importa el servicio de pacientes.
import com.sena.DATIUM.service.pacienteServicio;

// Permite que Spring gestione esta clase como un controlador REST.
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador REST para la entidad Paciente.
 * Expone endpoints para que el HTML pueda conectarse con la BD.
 */
@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "*")
public class pacienteController {

    // Inyecta automáticamente el servicio de pacientes.
    @Autowired
    private pacienteServicio pacienteServicio;

    /**
     * Registra un nuevo paciente.
     * Método POST - recibe datos del formulario HTML.
     * URL: http://localhost:8085/api/pacientes
     */
    @PostMapping
    public Paciente registrar(@RequestBody Paciente paciente) {
        return pacienteServicio.guardar(paciente);
    }

    /**
     * Consulta todos los pacientes registrados.
     * Método GET.
     * URL: http://localhost:8085/api/pacientes
     */
    @GetMapping
    public List<Paciente> consultarTodos() {
        return pacienteServicio.consultarTodos();
    }

    /**
     * Busca un paciente por su ID.
     * Método GET.
     * URL: http://localhost:8085/api/pacientes/{id}
     */
    @GetMapping("/{id}")
    public Paciente buscarPorId(@PathVariable int id) {
        return pacienteServicio.buscarPorId(id);
    }

    /**
     * Elimina un paciente por su ID.
     * Método DELETE.
     * URL: http://localhost:8085/api/pacientes/{id}
     */
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        pacienteServicio.eliminar(id);
    }
}