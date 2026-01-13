package servicio_inventario;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Agregar {
   private static final Logger LOGGER = Logger.getLogger(Agregar.class.getName());

    public static void main(String[] args) {
        int idServicio = 1;
        int idEquipo = 5;
        int cantidadUsada = 2;
        String sql = "INSERT INTO servicio_inventario (id_servicio, id_equipo, cantidad_usada) VALUES (?, ?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idServicio);
            ps.setInt(2, idEquipo);
            ps.setInt(3, cantidadUsada);
            ps.executeUpdate();
            System.out.println("Materiales vinculados al servicio.");
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al vincular inventario a servicio", ex);
        }
    }
}
