package asignaciones_tecnicos_zonas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Editar {
    public static void main(String[] args) {
        int idAsignacion = 1; 
        int nuevaZona = 2;

        String sql = "UPDATE asignaciones_tecnicos_zonas SET id_zona = ? WHERE id_asignacion = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, nuevaZona);
            ps.setInt(2, idAsignacion);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Asignación de zona actualizada.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
