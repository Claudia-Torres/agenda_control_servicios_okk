package notificaciones;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM notificaciones";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- BANDEJA DE NOTIFICACIONES ---");
            System.out.println("ID | USUARIO | MENSAJE | LEÍDO | FECHA");
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_notificacion") + " | " + 
                    rs.getInt("id_usuario") + " | " + 
                    rs.getString("mensaje") + " | " + 
                    (rs.getBoolean("leido") ? "SÍ" : "NO") + " | " + 
                    rs.getTimestamp("fecha")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
