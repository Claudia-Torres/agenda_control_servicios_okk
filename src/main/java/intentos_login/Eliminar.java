package intentos_login;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Eliminar {
    public static void main(String[] args) {
        int idEliminar = 1;
        String sql = "DELETE FROM intentos_login WHERE id_intento = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idEliminar);
            int filas = ps.executeUpdate();
            
            if (filas > 0) {
                System.out.println("Entrada de log eliminada.");
            } else {
                System.out.println("No se encontró el registro.");
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Eliminar.class.getName()).log(Level.SEVERE, "Error al eliminar log", ex);
        }
    }
}
