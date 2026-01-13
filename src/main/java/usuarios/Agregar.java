package usuarios;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Agregar {
    public static void main(String[] args) {
        String nombre = "Juan Perez";
        String correo = "juan.perez@email.com";
        String contrasena = "123456"; // En un sistema real, aquí iría encriptada
        String rol = "tecnico"; // 'administrador','tecnico','cliente'
        int id_zona = 1; // Debe existir en la tabla zonas

        String sql = "INSERT INTO usuarios (nombre, correo, contrasena, rol, id_zona) VALUES (?, ?, ?, ?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.setString(3, contrasena);
            ps.setString(4, rol);
            ps.setInt(5, id_zona);
            
            ps.executeUpdate();
            System.out.println("Usuario registrado correctamente.");

        } catch (SQLException ex) {
            Logger.getLogger(Agregar.class.getName()).log(Level.SEVERE, "Error al registrar usuario", ex);
        }
    }
}
