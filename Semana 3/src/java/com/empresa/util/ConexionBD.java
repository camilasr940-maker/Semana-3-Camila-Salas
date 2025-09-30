package com.empresa.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConexionBD {

    
    private static final String URL = "jdbc:mysql://localhost:3306/empresa?serverTimezone=UTC";
    private static final String USUARIO = "root";       
    private static final String CONTRASENA = "Cc20062606*"; 

    
    public static Connection getConnection() {
        Connection connection = null;
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
           

        } catch (SQLException e) {
            System.err.println("Error de SQL al conectar: " + e.getMessage());
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC no encontrado: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }

    
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
