package com.mycompany.datium.dao;
import com.mycompany.datium.conexion.conexionDB;
import com.mycompany.datium.modelo.usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class usuarioDAO {
    private Connection conexion;
    
    public usuarioDAO() throws SQLException {
        conexion = conexionDB.ObtenerConexion();
    }

    public void insertar(usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuarios (usuario, contraseña, rol) VALUES (?, ?, ?)";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, usuario.getusuario());
        ps.setString(2, usuario.getcontraseña());
        ps.setString(3, usuario.getrol());
        ps.executeUpdate();
    }

    public usuario login(String nombreUsuario, String contrasena) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND contraseña = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, nombreUsuario);
        ps.setString(2, contrasena);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new usuario(
                rs.getInt("id_usuario"),
                rs.getString("usuario"),
                null,
                rs.getString("rol")
            );
        }
        return null;
    }

    public List<usuario> consultarTodos() throws SQLException {
        List<usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new usuario(
                rs.getInt("id_usuario"),
                rs.getString("usuario"),
                null,
                rs.getString("rol")
            ));
        }
        return lista;
    }

    public void actualizarContrasena(int idUsuario, String nuevaContrasena) throws SQLException {
        String sql = "UPDATE usuarios SET contraseña = ? WHERE id_usuario = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, nuevaContrasena);
        ps.setInt(2, idUsuario);
        ps.executeUpdate();
    }

    public void eliminar(int idUsuario) throws SQLException {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idUsuario);
        ps.executeUpdate();
    }
}