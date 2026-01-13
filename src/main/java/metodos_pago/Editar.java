package metodos_pago;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Editar {
    public static void main(String[] args) {
        int idMetodo = 1; // ID del método de pago a editar
        String nuevoTipo = "transferencia"; // 'tarjeta','transferencia','efectivo'
        String nuevoDetalle = "Cuenta Ahorros Bancolombia #123456789";

        String sql = "UPDATE metodos_pago SET tipo = ?, detalle = ? WHERE id_metodo = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, nuevoTipo);
            ps.setString(2, nuevoDetalle);
            ps.setInt(3, idMetodo);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Método de pago actualizado exitosamente.");
            } else {
                System.out.println("No se encontró el registro.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
