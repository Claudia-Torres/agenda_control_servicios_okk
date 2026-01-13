package inventarios;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Editar {
    public static void main(String[] args) {
        int id_editar = 1; // El ID del equipo que quieres cambiar
        String nuevoNombre = "Router Cisco v3 (Actualizado)";
        int nuevaCantidad = 8;
        String nuevoEstado = "en_uso";

        String sql = "UPDATE inventarios SET nombre_equipo = ?, cantidad = ?, estado = ? WHERE id_equipo = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, nuevoNombre);
            ps.setInt(2, nuevaCantidad);
            ps.setString(3, nuevoEstado);
            ps.setInt(4, id_editar);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Inventario actualizado correctamente.");
            } else {
                System.out.println("No se encontró el equipo con ID: " + id_editar);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
