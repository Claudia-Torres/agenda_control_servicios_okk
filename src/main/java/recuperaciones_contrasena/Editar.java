package recuperaciones_contrasena;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Editar {
    public static void main(String[] args) {
        String tokenAValidar = "EL_TOKEN_RECIBIDO"; // El token que el usuario presenta
        boolean nuevoEstado = true;

        String sql = "UPDATE recuperaciones_contrasena SET usado = ? WHERE token = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setBoolean(1, nuevoEstado);
            ps.setString(2, tokenAValidar);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Token invalidado (marcado como usado).");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
