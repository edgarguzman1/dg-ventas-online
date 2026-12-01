/**
 *
 * @author Edgar Guzman
 */

import util.Conexion;
import java.sql.Connection;
import java.sql.SQLException;

public class Pruebaconexion {
    
     public static void main(String[] args) {

        Connection conexion = Conexion.conectar();

        if (conexion != null) {
            try {
                conexion.close();
                System.out.println("La conexión se cerró correctamente.");
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
    
}
