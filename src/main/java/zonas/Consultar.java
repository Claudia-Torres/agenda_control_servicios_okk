package zonas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Consultar {
    public static void main(String[] args) {
        // Usamos try-with-resources para cerrar todo automáticamente y evitar fugas de memoria
        String sql = "SELECT * FROM zonas";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            if (cn == null) {
                System.out.println("No se pudo establecer la conexión.");
                return;
            }

            System.out.println("--- LISTA DE ZONAS ---");
            
            // RECOMENDACIÓN: Usa 'while' en lugar de 'do-while' [cite: 7, 21]
            // Esto evita errores si la tabla está vacía.
            while (rs.next()) {
                int id = rs.getInt("id_zona");
                String nombre = rs.getString("nombre_zona");
                String desc = rs.getString("descripcion");

                // Verificamos si la descripción es nula para evitar advertencias
                if (desc == null) desc = "Sin descripción";

                System.out.println(id + " | " + nombre + " | " + desc);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, "Error al consultar: ", ex);
        }
    }
}