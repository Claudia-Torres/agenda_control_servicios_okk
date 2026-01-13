package servicio_inventario;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Editar {
    public static void main(String[] args) {
        int idServicio = 1;
        int idEquipo = 5; 
        int nuevaCantidad = 3; // Actualizamos la cantidad utilizada

        String sql = "UPDATE servicio_inventario SET cantidad_usada = ? WHERE id_servicio = ? AND id_equipo = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, nuevaCantidad);
            ps.setInt(2, idServicio);
            ps.setInt(3, idEquipo);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Cantidad de material actualizada correctamente.");
            } else {
                System.out.println("No se encontró el registro para actualizar.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
