
package controlador;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ImagenProductoServlet", urlPatterns = {"/imagen-producto"})
public class ImagenProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");

        if (nombre == null || nombre.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        String nombreArchivo = Paths.get(nombre).getFileName().toString();

        if (!nombreArchivo.equals(nombre)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        String carpeta = System.getProperty("user.home")
                + File.separator + "DGVentasOnline"
                + File.separator + "uploads";

        Path rutaImagen = Paths.get(carpeta, nombreArchivo);

        if (!Files.exists(rutaImagen)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String tipo = Files.probeContentType(rutaImagen);

        if (tipo == null || !tipo.startsWith("image/")) {
            response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
            return;
        }

        response.setContentType(tipo);

        Files.copy(rutaImagen, response.getOutputStream());
    }
}
