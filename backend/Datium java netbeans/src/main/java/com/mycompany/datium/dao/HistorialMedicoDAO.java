package com.mycompany.datium.dao;

import com.mycompany.datium.conexion.conexionDB;
import com.mycompany.datium.modelo.HistorialMedico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HistorialMedicoDAO {

    private Connection conexion;

    public HistorialMedicoDAO() throws SQLException {
        conexion = conexionDB.ObtenerConexion();
    }

    public void insertar(HistorialMedico historial) throws SQLException {
        String sql = "INSERT INTO historial_medico (observaciones, resultados, informes, examenes_id, paciente_id) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, historial.getObservaciones());
        ps.setString(2, historial.getResultados());
        ps.setString(3, historial.getInformes());
        if (historial.getExamenesId() > 0) {
            ps.setInt(4, historial.getExamenesId());
        } else {
            ps.setNull(4, java.sql.Types.INTEGER);
        }
        ps.setInt(5, historial.getPacienteId());
        ps.executeUpdate();
}

    public List<HistorialMedico> consultarTodos() throws SQLException {
        List<HistorialMedico> lista = new ArrayList<>();
        String sql = "SELECT * FROM historial_medico";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new HistorialMedico(
                rs.getInt("id_historial"),
                rs.getString("observaciones"),
                rs.getString("resultados"),
                rs.getString("informes"),
                rs.getInt("examenes_id"),
                rs.getInt("paciente_id")
            ));
        }
        return lista;
    }

    public List<HistorialMedico> consultarPorPaciente(int pacienteId) throws SQLException {
        List<HistorialMedico> lista = new ArrayList<>();
        String sql = "SELECT * FROM historial_medico WHERE paciente_id = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, pacienteId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new HistorialMedico(
                rs.getInt("id_historial"),
                rs.getString("observaciones"),
                rs.getString("resultados"),
                rs.getString("informes"),
                rs.getInt("examenes_id"),
                rs.getInt("paciente_id")
            ));
        }
        return lista;
    }

    public void actualizar(HistorialMedico historial) throws SQLException {
        String sql = "UPDATE historial_medico SET observaciones = ?, resultados = ?, informes = ? WHERE id_historial = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, historial.getObservaciones());
        ps.setString(2, historial.getResultados());
        ps.setString(3, historial.getInformes());
        ps.setInt(4, historial.getIdHistorial());
        ps.executeUpdate();
    }

    public void eliminar(int idHistorial) throws SQLException {
        String sql = "DELETE FROM historial_medico WHERE id_historial = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idHistorial);
        ps.executeUpdate();
    }
}