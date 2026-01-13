package inventarios;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Agregar {
    public static void main(String[] args) {
        String nombre = "Router Cisco v3";
        String descripcion = "Router de alta gama para empresas";
        int cantidad = 10;
        String estado = "disponible"; // Opciones: 'disponible', 'en_uso', 'mantenimiento'

        String sql = "INSERT INTO inventarios (nombre_equipo, descripcion, cantidad, estado) VALUES (?, ?, ?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setInt(3, cantidad);
            ps.setString(4, estado);
            
            ps.executeUpdate();
            System.out.println("Equipo agregado al inventario con éxito.");

        } catch (SQLException ex) {
            Logger.getLogger(Agregar.class.getName()).log(Level.SEVERE, "Error al insertar equipo", ex);
        }
    }
}
