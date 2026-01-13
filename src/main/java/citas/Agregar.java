package citas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Agregar {
    public static void main(String[] args) {
        int idServicio = 1;
        int idCliente = 1;
        int idTecnico = 2;
        String fecha = "2023-10-25"; // Formato YYYY-MM-DD
        String hora = "14:30:00";    // Formato HH:MM:SS
        String estado = "pendiente"; // 'pendiente','cumplido','cancelado','reprogramada'

        String sql = "INSERT INTO citas (id_servicio, id_cliente, id_tecnico, fecha, hora, estado) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idServicio);
            ps.setInt(2, idCliente);
            ps.setInt(3, idTecnico);
            ps.setString(4, fecha);
            ps.setString(5, hora);
            ps.setString(6, estado);
            
            ps.executeUpdate();
            System.out.println("Cita programada exitosamente.");

        } catch (SQLException ex) {
            Logger.getLogger(Agregar.class.getName()).log(Level.SEVERE, "Error al agendar cita", ex);
        }
    }
}
