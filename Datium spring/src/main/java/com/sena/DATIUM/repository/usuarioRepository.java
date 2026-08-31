package com.sena.DATIUM.repository;

import com.sena.DATIUM.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para la entidad Usuario.
 * Proporciona métodos CRUD automáticos.
 */
public interface usuarioRepository extends JpaRepository<Usuario, Integer> {

    // Busca un usuario por nombre de usuario y contraseña
    Usuario findByUsuarioAndContrasena(String usuario, String contrasena);
}
