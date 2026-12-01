
package controlador;

import dao.CategoriaDAO;
import modelo.Categoria;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ActualizarCategoriaServlet",
            urlPatterns = {"/admin/actualizar-categoria"})
public class ActualizarCategoriaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        int idCategoria = Integer.parseInt(
                request.getParameter("id_categoria"));

        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");

        Categoria categoria = new Categoria();

        categoria.setIdCategoria(idCategoria);
        categoria.setNombre(nombre);
        categoria.setDescripcion(descripcion);

        CategoriaDAO categoriaDAO = new CategoriaDAO();

        boolean actualizado = categoriaDAO.actualizar(categoria);

        if (actualizado) {
            response.sendRedirect(
                    request.getContextPath() + "/admin/categorias");
        } else {
            response.sendRedirect(
                    request.getContextPath()
                    + "/admin/editar-categoria?id="
                    + idCategoria + "&error=1");
        }
    }
}
