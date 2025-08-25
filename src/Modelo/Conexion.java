package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private Connection con;

    public Connection getConnection() {
        try {
            // Ruta absoluta de tu archivo Access
            String ruta = "C:/develop/Kasali/sis_java.accdb";
            
            // Cadena de conexión UCanAccess
            String url = "jdbc:ucanaccess://" + ruta;

            con = DriverManager.getConnection(url);
            return con;
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return null;
    }
}
