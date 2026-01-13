package servicios;

import utilidades.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class Agregar {
    public static void main(String[] args) {
        int idCliente = 1;  // ID de un usuario con rol 'cliente'
        int idTecnico = 2;  // ID de un usuario con rol 'tecnico'
        int idZona = 1;     // ID de una zona existente
        String descripcion = "Mantenimiento preventivo de aire acondicionado";
        String tipoServicio = "Mantenimiento";
        String estado = "pendiente";

        String sql = "INSERT INTO servicios (id_cliente, id_tecnico, id_zona, descripcion, tipo_servicio, estado) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idCliente);
            ps.setInt(2, idTecnico);
            ps.setInt(3, idZona);
            ps.setString(4, descripcion);
            ps.setString(5, tipoServicio);
            ps.setString(6, estado);
            
            ps.executeUpdate();
            System.out.println("Servicio registrado exitosamente.");

        } catch (SQLException ex) {
            Logger.getLogger(Agregar.class.getName()).log(Level.SEVERE, "Error al crear el servicio", ex);
        }
    }
}
