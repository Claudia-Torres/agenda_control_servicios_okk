package metodos_pago;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import utilidades.Conexion;


public class Agregar {
    private static final Logger LOGGER = Logger.getLogger(Agregar.class.getName());

    public static void main(String[] args) {
        int idUsuario = 1;
        String tipo = "tarjeta";
        String detalle = "Visa terminada en 4455";
        String sql = "INSERT INTO metodos_pago (id_usuario, tipo, detalle) VALUES (?, ?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.setString(2, tipo);
            ps.setString(3, detalle);
            ps.executeUpdate();
            System.out.println("Método de pago registrado.");
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al registrar método de pago", ex);
        }
    }
}
