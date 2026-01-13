package asignaciones_tecnicos_zonas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Agregar {
    public static void main(String[] args) {
        int idTecnico = 2; // ID del usuario con rol técnico
        int idZona = 1;    // ID de la zona asignada

        String sql = "INSERT INTO asignaciones_tecnicos_zonas (id_tecnico, id_zona) VALUES (?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idTecnico);
            ps.setInt(2, idZona);
            
            ps.executeUpdate();
            System.out.println("Técnico asignado a la zona correctamente.");

        } catch (SQLException ex) {
            Logger.getLogger(Agregar.class.getName()).log(Level.SEVERE, "Error al asignar zona", ex);
        }
    }
}
