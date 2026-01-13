package facturas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM facturas";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- LISTADO DE FACTURAS ---");
            System.out.println("ID | CLI | SERV | TOTAL | ESTADO | FECHA");
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_factura") + " | " + 
                    rs.getInt("id_cliente") + " | " + 
                    rs.getInt("id_servicio") + " | $" + 
                    rs.getDouble("total") + " | " + 
                    rs.getString("estado") + " | " + 
                    rs.getTimestamp("fecha_emision")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
