package zonas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Agregar {
    public static void main(String[] args) {
        // Datos a insertar
        String nombre_zona = "Zona Norte";
        String descripcion = "Sector industrial";

        // Usamos "?" como marcadores de posición para seguridad
        String sql = "INSERT INTO zonas (nombre_zona, descripcion) VALUES (?, ?)";

        // try-with-resources: asegura el cierre de la conexión y el statement automáticamente
        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, nombre_zona);
            ps.setString(2, descripcion);
            ps.executeUpdate();
            
            System.out.println("Registro agregado exitosamente.");

        } catch (SQLException ex) {
            Logger.getLogger(Agregar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}