package servicio_inventario;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Eliminar {
    public static void main(String[] args) {
        int idServicio = 1;
        int idEquipo = 5;

        String sql = "DELETE FROM servicio_inventario WHERE id_servicio = ? AND id_equipo = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idServicio);
            ps.setInt(2, idEquipo);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("El equipo ha sido desvinculado del servicio.");
            } else {
                System.out.println("No se encontró el registro para eliminar.");
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Eliminar.class.getName()).log(Level.SEVERE, "Error al eliminar material del servicio", ex);
        }
    }
}
