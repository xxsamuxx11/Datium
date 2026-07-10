package com.mycompany.datium.dao;

import com.mycompany.datium.conexion.conexionDB;
import com.mycompany.datium.modelo.Informes;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InformesDAO {

    private Connection conexion;

    public InformesDAO() throws SQLException {
        conexion = conexionDB.ObtenerConexion();
    }

    public void insertar(Informes informe) throws SQLException {
        String sql = "INSERT INTO informes (fecha, contenido, historial_id) VALUES (?, ?, ?)";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setDate(1, Date.valueOf(informe.getFecha()));
        ps.setString(2, informe.getContenido());
        ps.setInt(3, informe.getHistorialId());
        ps.executeUpdate();
    }

    public List<Informes> consultarTodos() throws SQLException {
        List<Informes> lista = new ArrayList<>();
        String sql = "SELECT * FROM informes";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new Informes(
                rs.getInt("id_informe"),
                rs.getDate("fecha").toLocalDate(),
                rs.getString("contenido"),
                rs.getInt("historial_id")
            ));
        }
        return lista;
    }

    public List<Informes> consultarPorHistorial(int historialId) throws SQLException {
        List<Informes> lista = new ArrayList<>();
        String sql = "SELECT * FROM informes WHERE historial_id = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, historialId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new Informes(
                rs.getInt("id_informe"),
                rs.getDate("fecha").toLocalDate(),
                rs.getString("contenido"),
                rs.getInt("historial_id")
            ));
        }
        return lista;
    }

    public void actualizar(Informes informe) throws SQLException {
        String sql = "UPDATE informes SET fecha = ?, contenido = ? WHERE id_informe = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setDate(1, Date.valueOf(informe.getFecha()));
        ps.setString(2, informe.getContenido());
        ps.setInt(3, informe.getIdInforme());
        ps.executeUpdate();
    }

    public void eliminar(int idInforme) throws SQLException {
        String sql = "DELETE FROM informes WHERE id_informe = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idInforme);
        ps.executeUpdate();
    }
}