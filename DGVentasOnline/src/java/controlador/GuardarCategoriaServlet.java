
package controlador;

import dao.CategoriaDAO;
import modelo.Categoria;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "GuardarCategoriaServlet",
            urlPatterns = {"/admin/guardar-categoria"})
public class GuardarCategoriaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");

        Categoria categoria = new Categoria();

        categoria.setNombre(nombre);
        categoria.setDescripcion(descripcion);
        categoria.setActiva(true);

        CategoriaDAO categoriaDAO = new CategoriaDAO();

        boolean guardado = categoriaDAO.guardar(categoria);

        if (guardado) {
            response.sendRedirect(
                    request.getContextPath() + "/admin/categorias");
        } else {
            response.sendRedirect(
                    request.getContextPath() + "/admin/nueva-categoria?error=1");
        }
    }
}
