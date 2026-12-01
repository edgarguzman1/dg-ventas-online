/**
 *
 * @author Edgar Guzman
 */

import dao.RolDAO;
import modelo.Rol;
import java.util.List;

public class PruebaRolDAO {
    
    public static void main(String[] args) {

    RolDAO dao = new RolDAO();

    List<Rol> roles = dao.listar();

    for (Rol rol : roles) {

        System.out.println("ID: " + rol.getIdRol());
        System.out.println("Nombre: " + rol.getNombre());
        System.out.println("Descripción: " + rol.getDescripcion());
        System.out.println("----------------------");
    }
}
    
}
