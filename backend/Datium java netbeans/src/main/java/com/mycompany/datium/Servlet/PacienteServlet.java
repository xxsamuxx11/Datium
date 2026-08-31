 package com.mycompany.datium.Servlet;
import com.mycompany.datium.dao.pacienteDAO;
import com.mycompany.datium.modelo.paciente;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/PacienteServlet")
public class PacienteServlet extends HttpServlet {

    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setStatus(200);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setContentType("application/json");

        String nombre = request.getParameter("nombre");
        String apellidos = request.getParameter("apellidos");
        int identificacion = Integer.parseInt(request.getParameter("identificacion"));
        String correo = request.getParameter("correo");
        String direccion = request.getParameter("direccion");
        String telefono = request.getParameter("telefono");

        paciente p = new paciente();
        p.setNombre(nombre + " " + apellidos);
        p.setIdentificacion(identificacion);
        p.setCorreo(correo);
        p.setDireccion(direccion);
        p.setTelefono(telefono);
        p.setTipoIdentificacion("CC");
        p.setUsuarioId(1);

        try {
            pacienteDAO dao = new pacienteDAO();
            dao.insertar(p);
            response.setStatus(200);
            response.getWriter().write("{\"mensaje\":\"Paciente registrado correctamente\"}");
        } catch (SQLException e) {
            response.setStatus(500);
            response.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setContentType("application/json");

        try {
            pacienteDAO dao = new pacienteDAO();
            StringBuilder json = new StringBuilder("[");
            var lista = dao.consultarTodos();
            for (int i = 0; i < lista.size(); i++) {
                paciente p = lista.get(i);
                json.append("{")
                    .append("\"nombre\":\"").append(p.getNombre()).append("\",")
                    .append("\"correo\":\"").append(p.getCorreo()).append("\"")
                    .append("}");
                if (i < lista.size() - 1) json.append(",");
            }
            json.append("]");
            response.getWriter().write(json.toString());
        } catch (SQLException e) {
            response.setStatus(500);
            response.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}