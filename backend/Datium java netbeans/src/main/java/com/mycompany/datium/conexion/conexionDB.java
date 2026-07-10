
package com.mycompany.datium.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/proyecto_samuel";
    private static final String USER = "root";
    private static final String PASSWORD = "root";
            
    public static  Connection ObtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    } 

}
