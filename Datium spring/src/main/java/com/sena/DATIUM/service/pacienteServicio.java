package com.sena.DATIUM.service;

// Importa la entidad Paciente para trabajar con sus datos.
import com.sena.DATIUM.model.Paciente;

// Importa el repositorio para acceder a la base de datos.
import com.sena.DATIUM.repository.pacienteRepository;

// Permite que Spring gestione esta clase como un servicio.
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio para la entidad Paciente.
 * Contiene la lógica de negocio del módulo de pacientes.
 */
@Service
public class pacienteServicio {

    // Inyecta automáticamente el repositorio de pacientes.
    @Autowired
    private pacienteRepository pacienteRepository;

    /**
     * Guarda un nuevo paciente en la base de datos.
     * @param paciente objeto con los datos del paciente
     * @return paciente guardado
     */
    public Paciente guardar(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    /**
     * Consulta todos los pacientes registrados.
     * @return lista de pacientes
     */
    public List<Paciente> consultarTodos() {
        return pacienteRepository.findAll();
    }

    /**
     * Busca un paciente por su ID.
     * @param id identificador del paciente
     * @return paciente encontrado o null
     */
    public Paciente buscarPorId(int id) {
        return pacienteRepository.findById(id).orElse(null);
    }

    /**
     * Elimina un paciente por su ID.
     * @param id identificador del paciente
     */
    public void eliminar(int id) {
        pacienteRepository.deleteById(id);
    }
}