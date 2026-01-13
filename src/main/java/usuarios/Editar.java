package usuarios;


import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Editar {
    public static void main(String[] args) {
        int id_usuario = 1; 
        String nuevoCorreo = "juan.actualizado@email.com";
        String nuevoRol = "administrador";

        String sql = "UPDATE usuarios SET correo = ?, rol = ? WHERE id_usuario = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, nuevoCorreo);
            ps.setString(2, nuevoRol);
            ps.setInt(3, id_usuario);
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Datos del usuario actualizados.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
