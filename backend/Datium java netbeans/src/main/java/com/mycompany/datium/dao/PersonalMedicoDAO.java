
package com.mycompany.datium.dao;

import com.mycompany.datium.conexion.conexionDB;
import com.mycompany.datium.modelo.PersonalMedico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonalMedicoDAO {

    private Connection conexion;

    public PersonalMedicoDAO() throws SQLException {
        conexion = conexionDB.ObtenerConexion();
    }

    public void insertar(PersonalMedico medico) throws SQLException {
        String sql = "INSERT INTO personal_medico (nombre, identificacion, telefono, correo, especialidad, usuario_id) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, medico.getNombre());
        ps.setString(2, medico.getIdentificacion());
        ps.setString(3, medico.getTelefono());
        ps.setString(4, medico.getCorreo());
        ps.setString(5, medico.getEspecialidad());
        ps.setInt(6, medico.getUsuarioId());
        ps.executeUpdate();
    }

    public List<PersonalMedico> consultarTodos() throws SQLException {
        List<PersonalMedico> lista = new ArrayList<>();
        String sql = "SELECT * FROM personal_medico";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new PersonalMedico(
                rs.getInt("medico_id"),
                rs.getString("nombre"),
                rs.getString("identificacion"),
                rs.getString("telefono"),
                rs.getString("correo"),
                rs.getString("especialidad"),
                rs.getInt("usuario_id")
            ));
        }
        return lista;
    }

    public PersonalMedico consultarPorId(int medicoId) throws SQLException {
        String sql = "SELECT * FROM personal_medico WHERE medico_id = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, medicoId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new PersonalMedico(
                rs.getInt("medico_id"),
                rs.getString("nombre"),
                rs.getString("identificacion"),
                rs.getString("telefono"),
                rs.getString("correo"),
                rs.getString("especialidad"),
                rs.getInt("usuario_id")
            );
        }
        return null;
    }

    public void actualizar(PersonalMedico medico) throws SQLException {
        String sql = "UPDATE personal_medico SET nombre = ?, identificacion = ?, telefono = ?, correo = ?, especialidad = ? WHERE medico_id = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, medico.getNombre());
        ps.setString(2, medico.getIdentificacion());
        ps.setString(3, medico.getTelefono());
        ps.setString(4, medico.getCorreo());
        ps.setString(5, medico.getEspecialidad());
        ps.setInt(6, medico.getMedicoId());
        ps.executeUpdate();
    }

    public void eliminar(int medicoId) throws SQLException {
        String sql = "DELETE FROM personal_medico WHERE medico_id = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, medicoId);
        ps.executeUpdate();
    }
}