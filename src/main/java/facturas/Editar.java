package facturas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Editar {
    public static void main(String[] args) {
        int idFactura = 1; 
        String nuevoEstado = "pagada";

        String sql = "UPDATE facturas SET estado = ? WHERE id_factura = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, nuevoEstado);
            ps.setInt(2, idFactura);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Factura actualizada a: " + nuevoEstado);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
