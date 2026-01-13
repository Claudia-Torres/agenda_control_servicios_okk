package utilidades;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class Conexion {
    
    private static final String URL = "jdbc:mysql://localhost:3306/agenda_control_servicios_OKK";
    private static final String USER = "root";
    private static final String PASSWORD = "room";
    
    
    public static Connection conectar(){
        try {
            Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexion exitosa a Mysql");
            return conexion;   
        } catch (SQLException e) {
            System.out.println("Error al conectar: "+ e.getMessage());
            return null;
        }
        }
}
   