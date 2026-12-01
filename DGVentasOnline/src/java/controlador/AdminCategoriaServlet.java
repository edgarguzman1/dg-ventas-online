
package controlador;

import dao.CategoriaDAO;
import modelo.Categoria;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "AdminCategoriaServlet", urlPatterns = {"/admin/categorias"})
public class AdminCategoriaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                        HttpServletResponse response)
            throws ServletException, IOException {

        CategoriaDAO categoriaDAO = new CategoriaDAO();

        List<Categoria> categorias = categoriaDAO.listar();

        request.setAttribute("categorias", categorias);

        request.getRequestDispatcher("/admin/categorias.jsp")
                .forward(request, response);
    }
}