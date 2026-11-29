package com.techservices.web.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexión JDBC hacia la base de datos MySQL para el módulo Web.
 * 
 * @author Juan Felipe Castañeda Cortes
 */
public class ConexionBD {

    private static final String URL_BD = "jdbc:mysql://localhost:3306/techservices_db?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO_BD = "root";
    private static final String CONTRASENA_BD = "";
    private static final String DRIVER_JDBC = "com.mysql.cj.jdbc.Driver";

    private ConexionBD() {
    }

    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName(DRIVER_JDBC);
            return DriverManager.getConnection(URL_BD, USUARIO_BD, CONTRASENA_BD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC MySQL no encontrado en el servidor.", e);
        }
    }
}
