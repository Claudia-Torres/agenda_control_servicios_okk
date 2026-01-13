package recuperaciones_contrasena;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Agregar {
    public static void main(String[] args) {
        int idUsuario = 1;
        String token = UUID.randomUUID().toString(); // Genera un token único
        
        // Calcular expiración (24 horas después)
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.HOUR, 24);
        Timestamp expiracion = new Timestamp(cal.getTimeInMillis());

        String sql = "INSERT INTO recuperaciones_contrasena (id_usuario, token, expiracion, usado) VALUES (?, ?, ?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idUsuario);
            ps.setString(2, token);
            ps.setTimestamp(3, expiracion);
            ps.setBoolean(4, false);
            
            ps.executeUpdate();
            System.out.println("Token de recuperación generado: " + token);

        } catch (SQLException ex) {
            Logger.getLogger(Agregar.class.getName()).log(Level.SEVERE, "Error al crear token", ex);
        }
    }
}
