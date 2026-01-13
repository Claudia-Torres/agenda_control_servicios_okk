package usuarios;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Eliminar {
    public static void main(String[] args) {
        int id_borrar = 1;
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, id_borrar);
            int filas = ps.executeUpdate();
            
            if (filas > 0) {
                System.out.println("Usuario eliminado.");
            } else {
                System.out.println("No se encontró usuario con ese ID.");
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Eliminar.class.getName()).log(Level.SEVERE, "Error al eliminar (Es posible que tenga registros asociados)", ex);
        }
    }
}
