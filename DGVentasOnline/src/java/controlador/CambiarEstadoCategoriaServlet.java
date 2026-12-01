
package controlador;

import dao.CategoriaDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "CambiarEstadoCategoriaServlet",
            urlPatterns = {"/admin/cambiar-estado-categoria"})
public class CambiarEstadoCategoriaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int idCategoria = Integer.parseInt(
                    request.getParameter("id"));

            boolean activa = Boolean.parseBoolean(
                    request.getParameter("activa"));

            CategoriaDAO categoriaDAO = new CategoriaDAO();

            categoriaDAO.cambiarEstado(idCategoria, activa);

        } catch (NumberFormatException e) {
            System.out.println("ID de categoría no válido.");
        }

        response.sendRedirect(
                request.getContextPath() + "/admin/categorias");
    }
}
