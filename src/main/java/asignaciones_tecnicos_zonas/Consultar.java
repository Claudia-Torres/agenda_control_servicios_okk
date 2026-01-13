package asignaciones_tecnicos_zonas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM asignaciones_tecnicos_zonas";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- ASIGNACIONES TÉCNICO-ZONA ---");
            System.out.println("ID ASIG | ID TÉCNICO | ID ZONA");
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_asignacion") + " | " + 
                    rs.getInt("id_tecnico") + " | " + 
                    rs.getInt("id_zona")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
