package inventarios;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM inventarios";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- LISTA DE INVENTARIO ---");
            System.out.println("ID | EQUIPO | CANT | ESTADO | DESC");
            
            while (rs.next()) {
                int id = rs.getInt("id_equipo");
                String nombre = rs.getString("nombre_equipo");
                int cant = rs.getInt("cantidad");
                String estado = rs.getString("estado");
                String desc = rs.getString("descripcion");
                if (desc == null) desc = "N/A";

                System.out.println(id + " | " + nombre + " | " + cant + " | " + estado + " | " + desc);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
