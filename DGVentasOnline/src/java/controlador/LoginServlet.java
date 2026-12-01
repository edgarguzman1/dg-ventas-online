
package controlador;

import dao.UsuarioDAO;
import modelo.Usuario;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombreUsuario = request.getParameter("nombre_usuario");
        String contrasena = request.getParameter("contrasena");

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        Usuario usuario = usuarioDAO.iniciarSesion(
                nombreUsuario, contrasena);

        if (usuario != null && usuario.getIdRol() == 1) {

            HttpSession sesion = request.getSession();

            sesion.setAttribute("usuario", usuario);

            response.sendRedirect(
                    request.getContextPath() + "/admin/productos");

        } else {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp?error=1");
        }
    }
}
