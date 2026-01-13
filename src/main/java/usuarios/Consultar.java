package usuarios;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM usuarios";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- LISTA DE USUARIOS ---");
            System.out.println("ID | NOMBRE | CORREO | ROL | ZONA ID");
            
            while (rs.next()) {
                int id = rs.getInt("id_usuario");
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");
                String rol = rs.getString("rol");
                int zona = rs.getInt("id_zona");

                System.out.println(id + " | " + nombre + " | " + correo + " | " + rol + " | " + (rs.wasNull() ? "N/A" : zona));
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
