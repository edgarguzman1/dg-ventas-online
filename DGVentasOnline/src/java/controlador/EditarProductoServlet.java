
package controlador;

import dao.ProductoDAO;
import modelo.Producto;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.CategoriaDAO;
import modelo.Categoria;
import java.util.List;

@WebServlet(urlPatterns = {"/admin/editar-producto"})
public class EditarProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    CategoriaDAO categoriaDAO = new CategoriaDAO();
    List<Categoria> categorias = categoriaDAO.listar();

    request.setAttribute("categorias", categorias);
        String idTexto = request.getParameter("id");

        if (idTexto == null || idTexto.isEmpty()) {
            response.sendRedirect(
                    request.getContextPath() + "/admin/productos");
            return;
        }

        try {

            int idProducto = Integer.parseInt(idTexto);

            ProductoDAO productoDAO = new ProductoDAO();

            Producto producto = productoDAO.buscarPorId(idProducto);

            if (producto != null) {

                request.setAttribute("producto", producto);

                request.getRequestDispatcher("/admin/editarProducto.jsp")
                        .forward(request, response);

            } else {

                response.sendRedirect(
                        request.getContextPath() + "/admin/productos");
            }

        } catch (NumberFormatException e) {

            response.sendRedirect(
                    request.getContextPath() + "/admin/productos");
        }
    }
}
