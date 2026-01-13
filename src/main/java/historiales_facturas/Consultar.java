package historiales_facturas;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;




public class Consultar {
   public static void main(String[] args) {
        String sql = "SELECT * FROM historiales_facturas";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- HISTORIAL DE CAMBIOS EN FACTURAS ---");
            System.out.println("ID HIST | ID FACT | ESTADO ANT | ESTADO NUEVO | FECHA");
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_historial") + " | " + 
                    rs.getInt("id_factura") + " | " + 
                    rs.getString("estado_anterior") + " | " + 
                    rs.getString("estado_nuevo") + " | " + 
                    rs.getTimestamp("fecha_cambio")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, "Error al consultar historial", ex);
        }
    }
}
