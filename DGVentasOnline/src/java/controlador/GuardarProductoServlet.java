
package controlador;

import dao.ProductoDAO;
import modelo.Producto;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;

@WebServlet(name = "GuardarProductoServlet", urlPatterns = {"/admin/guardar-producto"})
@MultipartConfig(
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 10 * 1024 * 1024
)
public class GuardarProductoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        String precioTexto = request.getParameter("precio");
        String categoriaTexto = request.getParameter("id_categoria");

        String imagenUrl = "";

        Part archivo = request.getPart("imagen");

        if (archivo != null && archivo.getSize() > 0) {

            String tipo = archivo.getContentType();

            if (tipo == null || !tipo.startsWith("image/")) {
                response.sendRedirect(
                        request.getContextPath() + "/admin/nuevoProducto.jsp?error=imagen");
                return;
            }

            String nombreOriginal = Paths.get(
                    archivo.getSubmittedFileName()).getFileName().toString();

            String extension = "";

            int punto = nombreOriginal.lastIndexOf(".");

            if (punto >= 0) {
                extension = nombreOriginal.substring(punto);
            }

            String nombreArchivo = UUID.randomUUID().toString() + extension;

            
String carpeta = System.getProperty("user.home")
        + File.separator + "DGVentasOnline"
        + File.separator + "uploads";

Path rutaCarpeta = Paths.get(carpeta);

Files.createDirectories(rutaCarpeta);

Path rutaImagen = rutaCarpeta.resolve(nombreArchivo);

Files.copy(
        archivo.getInputStream(),
        rutaImagen,
        java.nio.file.StandardCopyOption.REPLACE_EXISTING
);

imagenUrl = nombreArchivo;

        }

        try {

            double precio = Double.parseDouble(precioTexto);
            int idCategoria = Integer.parseInt(categoriaTexto);

            Producto producto = new Producto();

            producto.setNombre(nombre);
            producto.setDescripcion(descripcion);
            producto.setPrecio(precio);
            producto.setImagenUrl(imagenUrl);
            producto.setDisponible(true);
            producto.setIdCategoria(idCategoria);

            ProductoDAO productoDAO = new ProductoDAO();

            boolean guardado = productoDAO.guardar(producto);

            if (guardado) {
                response.sendRedirect(
                        request.getContextPath() + "/admin/productos");
            } else {
                response.sendRedirect(
                        request.getContextPath() + "/admin/nuevoProducto.jsp?error=guardar");
            }

        } catch (NumberFormatException e) {

            response.sendRedirect(
                    request.getContextPath() + "/admin/nuevoProducto.jsp?error=datos");
        }
    }
}

