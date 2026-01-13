package servicios;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM servicios";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- LISTA DE SERVICIOS ---");
            System.out.println("ID | CLIENTE | TECNICO | ESTADO | FECHA");
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_servicio") + " | " + 
                    rs.getInt("id_cliente") + " | " + 
                    rs.getInt("id_tecnico") + " | " + 
                    rs.getString("estado") + " | " + 
                    rs.getTimestamp("fecha_creacion")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
