package cl.fatstoregym.fatstoregym.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/fatstoregym";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    private ConexionDB(){}

    public static Connection obtener() throws SQLException {
        return DriverManager.getConnection(URL,USUARIO,CLAVE);
    }
}
