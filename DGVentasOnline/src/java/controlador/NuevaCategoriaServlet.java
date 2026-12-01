
package controlador;

import dao.CategoriaDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "NuevaCategoriaServlet", urlPatterns = {"/admin/nueva-categoria"})
public class NuevaCategoriaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                        HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/admin/nuevaCategoria.jsp")
                .forward(request, response);
    }
}
