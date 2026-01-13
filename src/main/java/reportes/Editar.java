package reportes;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;




public class Editar {
    public static void main(String[] args) {
        int idReporte = 1; // ID del reporte a modificar
        String nuevoTitulo = "Reparación Finalizada - Ajuste de Motor";
        String nuevaDesc = "Se detectó falla adicional en el motor de ventilación y se procedió a su lubricación.";

        String sql = "UPDATE reportes SET titulo = ?, descripcion = ? WHERE id_reporte = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, nuevoTitulo);
            ps.setString(2, nuevaDesc);
            ps.setInt(3, idReporte);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Reporte actualizado correctamente.");
            } else {
                System.out.println("No se encontró el reporte con ID: " + idReporte);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
