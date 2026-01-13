package intentos_login;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Agregar {
    // Definimos el Logger para esta clase
    private static final Logger LOGGER = Logger.getLogger(Agregar.class.getName());

    public static void main(String[] args) {
        int idUsuario = 1;
        String ip = "127.0.0.1";
        String sql = "INSERT INTO intentos_login (id_usuario, ip_address) VALUES (?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.setString(2, ip);
            ps.executeUpdate();
            System.out.println("Intento de login registrado.");
        } catch (SQLException ex) {
            // Reemplazamos printStackTrace por esto:
            LOGGER.log(Level.SEVERE, "Error al registrar intento de login", ex);
        }
    }
}
