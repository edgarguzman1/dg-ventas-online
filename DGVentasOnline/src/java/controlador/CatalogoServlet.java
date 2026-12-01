
package controlador;

import dao.ProductoDAO;
import dao.CategoriaDAO;
import modelo.Producto;
import modelo.Categoria;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "CatalogoServlet", urlPatterns = {"/catalogo", "/"})
public class CatalogoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        ProductoDAO productoDAO = new ProductoDAO();
        CategoriaDAO categoriaDAO = new CategoriaDAO();

        // Obtener productos y categorías
        List<Producto> productos = productoDAO.listar();
        List<Categoria> categorias = categoriaDAO.listar();

        // Obtener solamente las categorías activas
        List<Categoria> categoriasActivas = new ArrayList<>();

        for (Categoria categoria : categorias) {
            if (categoria.isActiva()) {
                categoriasActivas.add(categoria);
            }
        }

        // Obtener los filtros seleccionados
        String categoriaSeleccionada =
                request.getParameter("categoria");

        String buscar = request.getParameter("buscar");

        // Filtrar por categoría
        if (categoriaSeleccionada != null
                && !categoriaSeleccionada.isEmpty()) {

            try {
                int idCategoria =
                        Integer.parseInt(categoriaSeleccionada);

                List<Producto> productosFiltrados =
                        new ArrayList<>();

                for (Producto producto : productos) {
                    if (producto.getIdCategoria() == idCategoria) {
                        productosFiltrados.add(producto);
                    }
                }

                productos = productosFiltrados;

            } catch (NumberFormatException e) {
                categoriaSeleccionada = "";
            }
        }

        // Filtrar por nombre de producto
        if (buscar != null && !buscar.trim().isEmpty()) {

            List<Producto> productosFiltrados =
                    new ArrayList<>();

            String textoBuscar = buscar.trim().toLowerCase();

            for (Producto producto : productos) {

                if (producto.getNombre()
                        .toLowerCase()
                        .contains(textoBuscar)) {

                    productosFiltrados.add(producto);
                }
            }

            productos = productosFiltrados;
        }

        // Enviar información a la página
        request.setAttribute("productos", productos);
        request.setAttribute("categorias", categoriasActivas);
        request.setAttribute("categoriaSeleccionada",
                categoriaSeleccionada);
        request.setAttribute("buscar", buscar);

        request.getRequestDispatcher("/index.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
