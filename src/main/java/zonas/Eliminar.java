package zonas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Eliminar {
    public static void main(String[] args) {
        int id_eliminar = 2;
        String sql = "DELETE FROM zonas WHERE id_zona = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, id_eliminar);
            ps.executeUpdate();
            System.out.println("Zona eliminada con éxito.");
            
        } catch (SQLException ex) {
            Logger.getLogger(Eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}