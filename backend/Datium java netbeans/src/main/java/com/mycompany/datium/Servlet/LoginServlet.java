package com.mycompany.datium.Servlet;

import com.mycompany.datium.dao.usuarioDAO;
import com.mycompany.datium.modelo.usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setStatus(200);
    }

@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    response.setContentType("text/html;charset=UTF-8");
    response.getWriter().write(
        "<html><body>" +
        "<h2>Sistema de Gestion Clinica Medica</h2>" +
        "<p>Abra el archivo index.html desde su carpeta frontend para acceder al sistema.</p>" +
        "<p>Ruta: C:\\Users\\TILIN\\Desktop\\Datium\\frontend\\index.html</p>" +
        "</body></html>"
    );
}

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setContentType("application/json");

        String nombreUsuario = request.getParameter("usuario");
        String contrasena = request.getParameter("contrasena");

        System.out.println("Usuario recibido: " + nombreUsuario);
        System.out.println("Contrasena recibida: " + contrasena);

        try {
            usuarioDAO dao = new usuarioDAO();
            usuario resultado = dao.login(nombreUsuario, contrasena);
            if (resultado != null) {
                response.setStatus(200);
                response.getWriter().write("{\"mensaje\":\"Login exitoso\", \"rol\":\"" + resultado.getrol() + "\"}");
            } else {
                response.setStatus(401);
                response.getWriter().write("{\"error\":\"Credenciales incorrectas\"}");
            }
        } catch (SQLException e) {
            response.setStatus(500);
            response.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}