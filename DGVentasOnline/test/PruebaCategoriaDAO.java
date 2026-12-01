/**
 *
 * @author Edgar Guzman
 */

import dao.CategoriaDAO;
import modelo.Categoria;
import java.util.List;

public class PruebaCategoriaDAO {
    
    public static void main(String[] args) {

    CategoriaDAO dao = new CategoriaDAO();

    List<Categoria> categorias = dao.listar();

    for (Categoria categoria : categorias) {

        System.out.println("ID: " + categoria.getIdCategoria());
        System.out.println("Nombre: " + categoria.getNombre());
        System.out.println("Descripción: " + categoria.getDescripcion());
        System.out.println("----------------------");
    }
}
    
}
