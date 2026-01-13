package notificaciones;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Eliminar {
    public static void main(String[] args) {
        int idEliminar = 1;
        String sql = "DELETE FROM notificaciones WHERE id_notificacion = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idEliminar);
            int filas = ps.executeUpdate();
            
            if (filas > 0) {
                System.out.println("Notificación eliminada.");
            } else {
                System.out.println("No se encontró la notificación.");
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Eliminar.class.getName()).log(Level.SEVERE, "Error al eliminar notificación", ex);
        }
    }
}
