package servicios;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Editar {
    public static void main(String[] args) {
        int idServicio = 1; 
        String nuevoEstado = "en_proceso";
        int nuevoTecnico = 3; // ID de otro técnico

        String sql = "UPDATE servicios SET estado = ?, id_tecnico = ? WHERE id_servicio = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, nuevoEstado);
            ps.setInt(2, nuevoTecnico);
            ps.setInt(3, idServicio);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Servicio actualizado correctamente.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
