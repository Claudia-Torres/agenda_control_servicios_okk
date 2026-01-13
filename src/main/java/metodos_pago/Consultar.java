package metodos_pago;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Consultar {
    public static void main(String[] args) {
        String sql = "SELECT * FROM metodos_pago";

        try (Connection cn = Conexion.conectar(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("--- MÉTODOS DE PAGO REGISTRADOS ---");
            System.out.println("ID | ID_USUARIO | TIPO | DETALLE");
            
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_metodo") + " | " + 
                    rs.getInt("id_usuario") + " | " + 
                    rs.getString("tipo") + " | " + 
                    rs.getString("detalle")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(Consultar.class.getName()).log(Level.SEVERE, "Error al consultar métodos de pago", ex);
        }
    }
}
