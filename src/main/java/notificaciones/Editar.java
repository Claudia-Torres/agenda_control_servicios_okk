package notificaciones;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;




public class Editar {
    public static void main(String[] args) {
        int idNotificacion = 1; 
        boolean nuevoEstadoLeido = true;

        String sql = "UPDATE notificaciones SET leido = ? WHERE id_notificacion = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setBoolean(1, nuevoEstadoLeido);
            ps.setInt(2, idNotificacion);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Notificación marcada como leída.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
