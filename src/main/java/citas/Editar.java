package citas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import utilidades.Conexion;



public class Editar {
    public static void main(String[] args) {
        int idCita = 1; 
        String nuevaFecha = "2023-11-01";
        String nuevaHora = "09:00:00";
        String nuevoEstado = "reprogramada";

        String sql = "UPDATE citas SET fecha = ?, hora = ?, estado = ? WHERE id_cita = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, nuevaFecha);
            ps.setString(2, nuevaHora);
            ps.setString(3, nuevoEstado);
            ps.setInt(4, idCita);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Cita reprogramada correctamente.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
