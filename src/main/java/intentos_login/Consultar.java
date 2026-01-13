package intentos_login;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM intentos_login";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- REGISTRO DE INTENTOS DE LOGIN ---");
            System.out.println("ID | ID_USUARIO | IP_ADDRESS | FECHA/HORA");
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_intento") + " | " + 
                    rs.getInt("id_usuario") + " | " + 
                    rs.getString("ip_address") + " | " + 
                    rs.getTimestamp("fecha_intento")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, "Error al consultar logs de login", ex);
        }
    }
}
