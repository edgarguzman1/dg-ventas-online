/**
 *
 * @author Edgar Guzman
 */

import dao.UsuarioDAO;
import modelo.Usuario;
import java.util.List;

public class PruebaUsuarioDAO {
    
    public static void main(String[] args) {

    UsuarioDAO dao = new UsuarioDAO();

    List<Usuario> usuarios = dao.listar();

    if (usuarios.isEmpty()) {
        System.out.println("No hay usuarios registrados.");
    } else {

        for (Usuario usuario : usuarios) {

            System.out.println("ID: " + usuario.getIdUsuario());
            System.out.println("Nombre: " + usuario.getNombre());
            System.out.println("Usuario: " + usuario.getNombreUsuario());
            System.out.println("Correo: " + usuario.getCorreo());
            System.out.println("Rol: " + usuario.getIdRol());
            System.out.println("Activo: " + usuario.isActivo());
            System.out.println("----------------------");
        }
    }
}
    
}
