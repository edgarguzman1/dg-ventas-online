
package controlador;

import modelo.Usuario;
import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {"/admin/*"})
public class FiltroAdmin implements Filter {

    @Override
    public void init(FilterConfig filterConfig)
            throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest solicitud =
                (HttpServletRequest) request;

        HttpServletResponse respuesta =
                (HttpServletResponse) response;

        HttpSession sesion = solicitud.getSession(false);

        if (sesion != null
                && sesion.getAttribute("usuario") != null) {

            Usuario usuario =
                    (Usuario) sesion.getAttribute("usuario");

            if (usuario.getIdRol() == 1) {

                chain.doFilter(request, response);
                return;
            }
        }

        respuesta.sendRedirect(
                solicitud.getContextPath() + "/login.jsp");
    }

    @Override
    public void destroy() {
    }
}
