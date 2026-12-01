
package controlador;

import dao.CategoriaDAO;
import modelo.Categoria;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/editar-categoria")
public class EditarCategoriaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int idCategoria = Integer.parseInt(
                request.getParameter("id"));

        CategoriaDAO categoriaDAO = new CategoriaDAO();

        Categoria categoria =
                categoriaDAO.buscarPorId(idCategoria);

        if (categoria != null) {

            request.setAttribute("categoria", categoria);

            request.getRequestDispatcher(
                    "/admin/editarCategoria.jsp")
                    .forward(request, response);

        } else {

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin/categorias");
        }
    }
}
