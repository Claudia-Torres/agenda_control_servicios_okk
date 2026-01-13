package reportes;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM reportes";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- LISTADO DE REPORTES TÉCNICOS ---");
            System.out.println("ID | TÉCNICO | SERVICIO | TÍTULO | FECHA");
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_reporte") + " | " + 
                    rs.getInt("id_tecnico") + " | " + 
                    rs.getInt("id_servicio") + " | " + 
                    rs.getString("titulo") + " | " + 
                    rs.getTimestamp("fecha_reporte")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, "Error al consultar reportes", ex);
        }
    }
}
