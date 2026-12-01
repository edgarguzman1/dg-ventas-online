
package controlador;

import dao.ProductoDAO;
import modelo.Producto;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet(urlPatterns = {"/admin/actualizar-producto"})
@MultipartConfig
public class ActualizarProductoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            int idProducto = Integer.parseInt(
                    request.getParameter("id_producto"));

            ProductoDAO productoDAO = new ProductoDAO();

            // Buscamos el producto que vamos a modificar
            Producto producto = productoDAO.buscarPorId(idProducto);

            if (producto == null) {
                response.sendRedirect(
                        request.getContextPath() + "/admin/productos");
                return;
            }

            // Actualizamos los datos del producto
            producto.setNombre(request.getParameter("nombre"));
            producto.setDescripcion(request.getParameter("descripcion"));
            producto.setPrecio(Double.parseDouble(
                    request.getParameter("precio")));
            producto.setIdCategoria(Integer.parseInt(
                    request.getParameter("id_categoria")));
            producto.setDisponible(Boolean.parseBoolean(
                    request.getParameter("disponible")));

            // Revisamos si seleccionaron una nueva imagen
            Part archivo = request.getPart("imagen");

            if (archivo != null && archivo.getSize() > 0) {

                String tipo = archivo.getContentType();

                if (tipo == null || !tipo.startsWith("image/")) {
                    response.sendRedirect(
                            request.getContextPath()
                            + "/admin/editar-producto?id="
                            + idProducto + "&error=imagen");
                    return;
                }

                String nombreOriginal = Paths.get(
                        archivo.getSubmittedFileName())
                        .getFileName().toString();

                String extension = "";

                int punto = nombreOriginal.lastIndexOf(".");

                if (punto >= 0) {
                    extension = nombreOriginal.substring(punto);
                }

                String nombreArchivo = UUID.randomUUID().toString()
                        + extension;

                String carpeta = System.getProperty("user.home")
                        + File.separator + "DGVentasOnline"
                        + File.separator + "uploads";

                Files.createDirectories(Paths.get(carpeta));

                Path rutaImagen = Paths.get(carpeta, nombreArchivo);

                Files.copy(archivo.getInputStream(),
                        rutaImagen,
                        StandardCopyOption.REPLACE_EXISTING);

                // Guardamos el nombre de la nueva imagen
                producto.setImagenUrl(nombreArchivo);
            }

            // Si no seleccionó imagen, se conserva la anterior
            boolean actualizado = productoDAO.actualizar(producto);

            if (actualizado) {
                response.sendRedirect(
                        request.getContextPath() + "/admin/productos");
            } else {
                response.sendRedirect(
                        request.getContextPath()
                        + "/admin/editar-producto?id="
                        + idProducto + "&error=actualizar");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect(
                    request.getContextPath() + "/admin/productos");
        }
    }
}
