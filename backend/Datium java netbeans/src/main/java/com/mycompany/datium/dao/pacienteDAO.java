package com.mycompany.datium.dao;

import com.mycompany.datium.conexion.conexionDB;
import com.mycompany.datium.modelo.paciente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class pacienteDAO {

    private Connection conexion;

    public pacienteDAO() throws SQLException {
        conexion = conexionDB.ObtenerConexion();
    }

public void insertar(paciente paciente) throws SQLException {
    String sql = "INSERT INTO paciente (nombre, identificacion, tipo_identificacion, direccion, telefono, correo, usuario_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
    PreparedStatement ps = conexion.prepareStatement(sql);
    ps.setString(1, paciente.getNombre());
    ps.setInt(2, paciente.getIdentificacion());
    ps.setString(3, paciente.getTipoIdentificacion());
    ps.setString(4, paciente.getDireccion());
    ps.setString(5, paciente.getTelefono());
    ps.setString(6, paciente.getCorreo());
    ps.setInt(7, paciente.getUsuarioId());
    ps.executeUpdate();
}

    public List<paciente> consultarTodos() throws SQLException {
        List<paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM paciente";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new paciente(
                rs.getInt("id_paciente"),
                rs.getString("nombre"),
                rs.getInt("identificacion"),
                rs.getString("tipo_identificacion"),
                rs.getString("direccion"),
                rs.getString("telefono"),
                rs.getString("correo"),
                rs.getInt("usuario_id")
            ));
        }
        return lista;
    }

    public paciente consultarPorId(int idPaciente) throws SQLException {
        String sql = "SELECT * FROM paciente WHERE id_paciente = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idPaciente);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new paciente(
                rs.getInt("id_paciente"),
                rs.getString("nombre"),
                rs.getInt("identificacion"),
                rs.getString("tipo_identificacion"),
                rs.getString("direccion"),
                rs.getString("telefono"),
                rs.getString("correo"),
                rs.getInt("usuario_id")
            );
        }
        return null;
    }

    public void actualizar(paciente paciente) throws SQLException {
        String sql = "UPDATE paciente SET nombre = ?, identificacion = ?, tipo_identificacion = ?, direccion = ?, telefono = ? WHERE id_paciente = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, paciente.getNombre());
        ps.setInt(2, paciente.getIdentificacion());
        ps.setString(3, paciente.getTipoIdentificacion());
        ps.setString(4, paciente.getDireccion());
        ps.setString(5, paciente.getTelefono());
        ps.setInt(6, paciente.getIdPaciente());
        ps.executeUpdate();
    }

    public void eliminar(int idPaciente) throws SQLException {
        String sql = "DELETE FROM paciente WHERE id_paciente = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idPaciente);
        ps.executeUpdate();
        
       
        
    }
}
