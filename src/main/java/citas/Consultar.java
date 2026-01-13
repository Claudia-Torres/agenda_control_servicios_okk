package citas;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import utilidades.Conexion;


public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM citas";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- LISTA DE CITAS AGENDADAS ---");
            System.out.println("ID | SERV | CLI | TEC | FECHA | HORA | ESTADO");
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_cita") + " | " + 
                    rs.getInt("id_servicio") + " | " + 
                    rs.getInt("id_cliente") + " | " + 
                    rs.getInt("id_tecnico") + " | " + 
                    rs.getDate("fecha") + " | " + 
                    rs.getTime("hora") + " | " + 
                    rs.getString("estado")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
