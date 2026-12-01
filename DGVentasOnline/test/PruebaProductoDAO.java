
/**
 *
 * @author Edgar Guzman
 */

import dao.ProductoDAO;
import modelo.Producto;
import java.util.List;

public class PruebaProductoDAO {
    
    public static void main(String[] args) {

    ProductoDAO dao = new ProductoDAO();

    List<Producto> productos = dao.listar();

    for (Producto producto : productos) {

        System.out.println("ID: " + producto.getIdProducto());
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Descripción: " + producto.getDescripcion());
        System.out.println("Precio: $" + producto.getPrecio());
        System.out.println("Disponible: " + producto.isDisponible());
        System.out.println("----------------------");
    }
}
    
}
