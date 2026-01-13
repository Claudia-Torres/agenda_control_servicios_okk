package reportes;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Agregar {
    public static void main(String[] args) {
        int idTecnico = 2; 
        int idServicio = 1;
        String titulo = "Reparación Exitosa";
        String descripcion = "Se realizó el cambio de filtros y carga de gas.";

        String sql = "INSERT INTO reportes (id_tecnico, id_servicio, titulo, descripcion) VALUES (?, ?, ?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idTecnico);
            ps.setInt(2, idServicio);
            ps.setString(3, titulo);
            ps.setString(4, descripcion);
            ps.executeUpdate();
            System.out.println("Reporte guardado correctamente.");
        } catch (SQLException ex) {
            Logger.getLogger(Agregar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
