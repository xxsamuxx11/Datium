package com.mycompany.datium.dao;

import com.mycompany.datium.conexion.conexionDB;
import com.mycompany.datium.modelo.Resultados;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class ResultadosDAO {

    private Connection conexion;

    public ResultadosDAO() throws SQLException {
        conexion = conexionDB.ObtenerConexion();
    }

    public void insertar(Resultados resultado) throws SQLException {
        String sql = "INSERT INTO resultados (tipo_examen, fecha, contenido, historial_id) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, resultado.getTipoExamen());
        ps.setTimestamp(2, Timestamp.valueOf(resultado.getFecha()));
        ps.setString(3, resultado.getContenido());
        ps.setInt(4, resultado.getHistorialId());
        ps.executeUpdate();
    }

    public List<Resultados> consultarTodos() throws SQLException {
        List<Resultados> lista = new ArrayList<>();
        String sql = "SELECT * FROM resultados";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new Resultados(
                rs.getInt("id_informe"),
                rs.getString("tipo_examen"),
                rs.getTimestamp("fecha").toLocalDateTime(),
                rs.getString("contenido"),
                rs.getInt("historial_id")
            ));
        }
        return lista;
    }

    public List<Resultados> consultarPorHistorial(int historialId) throws SQLException {
        List<Resultados> lista = new ArrayList<>();
        String sql = "SELECT * FROM resultados WHERE historial_id = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, historialId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new Resultados(
                rs.getInt("id_informe"),
                rs.getString("tipo_examen"),
                rs.getTimestamp("fecha").toLocalDateTime(),
                rs.getString("contenido"),
                rs.getInt("historial_id")
            ));
        }
        return lista;
    }

    public void actualizar(Resultados resultado) throws SQLException {
        String sql = "UPDATE resultados SET tipo_examen = ?, fecha = ?, contenido = ? WHERE id_informe = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, resultado.getTipoExamen());
        ps.setTimestamp(2, Timestamp.valueOf(resultado.getFecha()));
        ps.setString(3, resultado.getContenido());
        ps.setInt(4, resultado.getIdInforme());
        ps.executeUpdate();
    }

    public void eliminar(int idInforme) throws SQLException {
        String sql = "DELETE FROM resultados WHERE id_informe = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idInforme);
        ps.executeUpdate();
    }
}