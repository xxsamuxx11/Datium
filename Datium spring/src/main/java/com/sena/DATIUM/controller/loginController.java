package com.sena.DATIUM.controller;

import com.sena.DATIUM.model.Usuario;
import com.sena.DATIUM.repository.usuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Controlador REST para el login de usuarios.
 * Recibe las credenciales desde React y las verifica en la BD.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class loginController {

    @Autowired
    private usuarioRepository usuarioRepository;

    /**
     * Verifica las credenciales del usuario.
     * Método POST.
     * URL: http://localhost:8085/api/login
     */
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> credenciales) {

        String usuario = credenciales.get("usuario");
        String contrasena = credenciales.get("contrasena");

        Usuario encontrado = usuarioRepository
            .findByUsuarioAndContrasena(usuario, contrasena);

        Map<String, String> respuesta = new HashMap<>();

        if (encontrado != null) {
            respuesta.put("mensaje", "Login exitoso");
            respuesta.put("rol", encontrado.getRol());
        } else {
            respuesta.put("error", "Credenciales incorrectas");
        }

        return respuesta;
    }
}