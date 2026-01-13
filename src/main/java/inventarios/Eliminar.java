package inventarios;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Eliminar {
    public static void main(String[] args) {
        int id_eliminar = 1;
        String sql = "DELETE FROM inventarios WHERE id_equipo = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, id_eliminar);
            int filas = ps.executeUpdate();
            
            if (filas > 0) {
                System.out.println("Equipo eliminado del inventario.");
            } else {
                System.out.println("El ID especificado no existe.");
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
