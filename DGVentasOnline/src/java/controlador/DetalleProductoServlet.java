
package controlador;

import dao.ProductoDAO;
import modelo.Producto;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "DetalleProductoServlet",
            urlPatterns = {"/detalle-producto"})
public class DetalleProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener el ID del producto desde la URL
        String id = request.getParameter("id");

        if (id == null || id.isEmpty()) {
            response.sendRedirect(
                    request.getContextPath() + "/catalogo");
            return;
        }

        try {
            int idProducto = Integer.parseInt(id);

            // Buscar el producto en la base de datos
            ProductoDAO productoDAO = new ProductoDAO();

            Producto producto =
                    productoDAO.buscarPorId(idProducto);

            if (producto != null && producto.isDisponible()) {

                request.setAttribute("producto", producto);

                request.getRequestDispatcher(
                        "/detalleProducto.jsp")
                        .forward(request, response);

            } else {
                response.sendRedirect(
                        request.getContextPath() + "/catalogo");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect(
                    request.getContextPath() + "/catalogo");
        }
    }
}
