package main.java.com.clinica.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySQL {

    public static Connection conectar() {
        Connection cn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            cn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/clinica?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "ASHER#11"
            );

            System.out.println("Conexión exitosa");

        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el driver -> " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error SQL -> " + e.getMessage());
        }

        return cn;
    }
}
