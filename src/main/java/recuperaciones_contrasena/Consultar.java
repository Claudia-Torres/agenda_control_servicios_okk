package recuperaciones_contrasena;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM recuperaciones_contrasena";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- REGISTRO DE RECUPERACIONES ---");
            System.out.println("ID | USER | TOKEN | EXPIRACIÓN | USADO");
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_recuperacion") + " | " + 
                    rs.getInt("id_usuario") + " | " + 
                    rs.getString("token").substring(0, 8) + "... | " + 
                    rs.getTimestamp("expiracion") + " | " + 
                    (rs.getBoolean("usado") ? "SÍ" : "NO")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
