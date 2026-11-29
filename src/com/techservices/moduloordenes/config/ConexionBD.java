package com.techservices.moduloordenes.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexión única (Patrón Singleton) hacia la base de datos MySQL
 * mediante el controlador oficial JDBC.
 * 
 * @author Juan Felipe Castañeda Cortes
 * @version 1.0
 */
public class ConexionBD {

    private static final String URL_BD = "jdbc:mysql://localhost:3306/techservices_db?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO_BD = "root";
    private static final String CONTRASENA_BD = "";
    private static final String DRIVER_JDBC = "com.mysql.cj.jdbc.Driver";

    private static Connection conexionInstancia = null;

    private ConexionBD() {
        // Constructor privado para evitar instanciación externa
    }

    /**
     * Obtiene una conexión activa con la base de datos MySQL.
     * 
     * @return Objeto Connection activo
     * @throws SQLException Si ocurre un fallo en la conexión JDBC
     */
    public static Connection obtenerConexion() throws SQLException {
        try {
            if (conexionInstancia == null || conexionInstancia.isClosed()) {
                Class.forName(DRIVER_JDBC);
                conexionInstancia = DriverManager.getConnection(URL_BD, USUARIO_BD, CONTRASENA_BD);
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("Error: No se encontró el driver JDBC de MySQL en el Classpath.", e);
        }
        return conexionInstancia;
    }

    /**
     * Cierra de forma segura la conexión activa con la base de datos.
     */
    public static void cerrarConexion() {
        if (conexionInstancia != null) {
            try {
                if (!conexionInstancia.isClosed()) {
                    conexionInstancia.close();
                }
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión JDBC: " + e.getMessage());
            }
        }
    }
}
