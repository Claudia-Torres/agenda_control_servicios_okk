package facturas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Agregar {
    public static void main(String[] args) {
        int idCliente = 1;   // ID del usuario cliente
        int idServicio = 1;  // ID del servicio realizado
        double total = 150.50;
        String estado = "pendiente"; // 'pendiente', 'pagada', 'anulada'

        String sql = "INSERT INTO facturas (id_cliente, id_servicio, total, estado) VALUES (?, ?, ?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idCliente);
            ps.setInt(2, idServicio);
            ps.setDouble(3, total);
            ps.setString(4, estado);
            
            ps.executeUpdate();
            System.out.println("Factura generada con éxito.");

        } catch (SQLException ex) {
            Logger.getLogger(Agregar.class.getName()).log(Level.SEVERE, "Error al generar factura", ex);
        }
    }
}
