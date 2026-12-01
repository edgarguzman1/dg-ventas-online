
import modelo.Producto;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProductoTest {

    @Test
    public void probarDatosProducto() {

        Producto producto = new Producto();

        producto.setNombre("Playera Hugo BOSS");
        producto.setPrecio(900.00);
        producto.setDisponible(true);

        assertEquals("Playera Hugo BOSS", producto.getNombre());
        assertEquals(900.00, producto.getPrecio(), 0.01);
        assertTrue(producto.isDisponible());
    }
}
