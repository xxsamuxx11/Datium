//Define 
package com.sena.DATIUM.repository;
// Importa la entidad Paciente que será administrada por el repositorio.
import com.sena.DATIUM.model.Paciente;
// Importa la interfaz JpaRepository, que proporciona los métodos
// necesarios para realizar operaciones CRUD sobre la base de datos.
import org.springframework.data.jpa.repository.JpaRepository;

public interface pacienteRepository extends JpaRepository<Paciente, Integer>{
    /**
 * Repositorio para la entidad Paciente.
 * Extiende JpaRepository para heredar automáticamente métodos CRUD:
 * save()       -> Guarda un registro
 * findAll()    -> Consulta todos los registros
 * findById()   -> Busca por ID
 * deleteById() -> Elimina por ID
 */
}



