package com.mycompany.datium.dao;

import com.mycompany.datium.conexion.conexionDB;
import com.mycompany.datium.modelo.SubidaExamen;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SubidaExamenDAO {

    private Connection conexion;

    public SubidaExamenDAO() throws SQLException {
        conexion = conexionDB.ObtenerConexion();
    }

    public void insertar(SubidaExamen subida) throws SQLException {
        String sql = "INSERT INTO subida_examen (tipo_examen, fecha, medico_id) VALUES (?, ?, ?)";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, subida.getTipoExamen());
        ps.setDate(2, Date.valueOf(subida.getFecha()));
        ps.setInt(3, subida.getMedicoId());
        ps.executeUpdate();
    }

    public List<SubidaExamen> consultarTodos() throws SQLException {
        List<SubidaExamen> lista = new ArrayList<>();
        String sql = "SELECT * FROM subida_examen";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new SubidaExamen(
                rs.getInt("id_subida_examen"),
                rs.getString("tipo_examen"),
                rs.getDate("fecha").toLocalDate(),
                rs.getInt("medico_id")
            ));
        }
        return lista;
    }

    public SubidaExamen consultarPorId(int idSubidaExamen) throws SQLException {
        String sql = "SELECT * FROM subida_examen WHERE id_subida_examen = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idSubidaExamen);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new SubidaExamen(
                rs.getInt("id_subida_examen"),
                rs.getString("tipo_examen"),
                rs.getDate("fecha").toLocalDate(),
                rs.getInt("medico_id")
            );
        }
        return null;
    }

    public void actualizar(SubidaExamen subida) throws SQLException {
        String sql = "UPDATE subida_examen SET tipo_examen = ?, fecha = ?, medico_id = ? WHERE id_subida_examen = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, subida.getTipoExamen());
        ps.setDate(2, Date.valueOf(subida.getFecha()));
        ps.setInt(3, subida.getMedicoId());
        ps.setInt(4, subida.getIdSubidaExamen());
        ps.executeUpdate();
    }

    public void eliminar(int idSubidaExamen) throws SQLException {
        String sql = "DELETE FROM subida_examen WHERE id_subida_examen = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idSubidaExamen);
        ps.executeUpdate();
    }
}