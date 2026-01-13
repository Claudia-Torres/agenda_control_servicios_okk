package zonas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Editar {
    public static void main(String[] args) {
        int id_editar = 2; 
        String new_nombre = "Zona Occidente";
        String new_descripcion = "Actualización de oficina principal";

        String sql = "UPDATE zonas SET nombre_zona = ?, descripcion = ? WHERE id_zona = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, new_nombre);
            ps.setString(2, new_descripcion);
            ps.setInt(3, id_editar);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Zona actualizada correctamente.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}