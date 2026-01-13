package intentos_login;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Editar {
    public static void main(String[] args) {
        int idIntento = 1; 
        String nuevaIp = "192.168.1.100";

        String sql = "UPDATE intentos_login SET ip_address = ? WHERE id_intento = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, nuevaIp);
            ps.setInt(2, idIntento);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Registro de login actualizado.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
