package servicio_inventario;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;




public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM servicio_inventario";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- MATERIALES USADOS POR SERVICIO ---");
            System.out.println("ID SERV | ID EQUIPO | CANTIDAD USADA");
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_servicio") + " | " + 
                    rs.getInt("id_equipo") + " | " + 
                    rs.getInt("cantidad_usada")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, "Error al consultar materiales", ex);
        }
    }
}
