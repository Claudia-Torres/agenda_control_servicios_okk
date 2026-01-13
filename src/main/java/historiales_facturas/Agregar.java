package historiales_facturas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Agregar {
    public static void main(String[] args) {
        int idFactura = 1; 
        String estadoAnterior = "pendiente";
        String estadoNuevo = "pagada";

        String sql = "INSERT INTO historiales_facturas (id_factura, estado_anterior, estado_nuevo) VALUES (?, ?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idFactura);
            ps.setString(2, estadoAnterior);
            ps.setString(3, estadoNuevo);
            
            ps.executeUpdate();
            System.out.println("Historial de factura registrado correctamente.");

        } catch (SQLException ex) {
            Logger.getLogger(Agregar.class.getName()).log(Level.SEVERE, "Error al insertar en historial", ex);
        }
    }
}
