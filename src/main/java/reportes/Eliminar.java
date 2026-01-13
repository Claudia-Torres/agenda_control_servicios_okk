package reportes;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;




public class Eliminar {
    public static void main(String[] args) {
        int idEliminar = 1;
        String sql = "DELETE FROM reportes WHERE id_reporte = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idEliminar);
            int filas = ps.executeUpdate();
            
            if (filas > 0) {
                System.out.println("Reporte eliminado con éxito.");
            } else {
                System.out.println("No se pudo eliminar: ID no encontrado.");
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Eliminar.class.getName()).log(Level.SEVERE, "Error al eliminar el reporte", ex);
        }
    }
}
