package servicios;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Eliminar {
    public static void main(String[] args) {
        int idEliminar = 1;
        String sql = "DELETE FROM servicios WHERE id_servicio = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idEliminar);
            int filas = ps.executeUpdate();
            
            if (filas > 0) {
                System.out.println("Servicio eliminado de la base de datos.");
            } else {
                System.out.println("No se encontró el servicio con ID: " + idEliminar);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Eliminar.class.getName()).log(Level.SEVERE, "No se puede eliminar: el servicio tiene registros relacionados (citas/facturas).", ex);
        }
    }
}
