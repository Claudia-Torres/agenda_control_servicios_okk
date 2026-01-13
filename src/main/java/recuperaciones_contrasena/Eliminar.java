package recuperaciones_contrasena;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Eliminar {
    public static void main(String[] args) {
        int idBorrar = 1;
        String sql = "DELETE FROM recuperaciones_contrasena WHERE id_recuperacion = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idBorrar);
            int filas = ps.executeUpdate();
            
            if (filas > 0) {
                System.out.println("Registro de recuperación eliminado.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
