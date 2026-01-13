package notificaciones;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Agregar {
    public static void main(String[] args) {
        int idUsuario = 1; // ID del usuario que recibirá la notificación
        String mensaje = "Su cita ha sido programada para el próximo lunes.";
        boolean leido = false;

        String sql = "INSERT INTO notificaciones (id_usuario, mensaje, leido) VALUES (?, ?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idUsuario);
            ps.setString(2, mensaje);
            ps.setBoolean(3, leido);
            
            ps.executeUpdate();
            System.out.println("Notificación enviada con éxito.");

        } catch (SQLException ex) {
            Logger.getLogger(Agregar.class.getName()).log(Level.SEVERE, "Error al crear notificación", ex);
        }
    }
}
