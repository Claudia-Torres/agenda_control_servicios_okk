package historiales_facturas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Editar {
    public static void main(String[] args) {
        int idHistorial = 1;
        String correccionEstado = "anulada";

        String sql = "UPDATE historiales_facturas SET estado_nuevo = ? WHERE id_historial = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, correccionEstado);
            ps.setInt(2, idHistorial);
            
            ps.executeUpdate();
            System.out.println("Historial corregido.");
            
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
