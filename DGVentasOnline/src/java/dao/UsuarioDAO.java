
package dao;

/**
 *
 * @author Edgar Guzman
 */

import modelo.Usuario;
import util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    
    public List<Usuario> listar() {

    List<Usuario> lista = new ArrayList<>();

    String sql = "SELECT id_usuario, nombre, nombre_usuario, "
            + "correo, id_rol, activo FROM usuarios";

    try {
        Connection conexion = Conexion.conectar();
        PreparedStatement consulta = conexion.prepareStatement(sql);
        ResultSet resultado = consulta.executeQuery();

        while (resultado.next()) {

            Usuario usuario = new Usuario();

            usuario.setIdUsuario(resultado.getInt("id_usuario"));
            usuario.setNombre(resultado.getString("nombre"));
            usuario.setNombreUsuario(resultado.getString("nombre_usuario"));
            usuario.setCorreo(resultado.getString("correo"));
            usuario.setIdRol(resultado.getInt("id_rol"));
            usuario.setActivo(resultado.getBoolean("activo"));

            lista.add(usuario);
        }

        resultado.close();
        consulta.close();
        conexion.close();

    } catch (SQLException e) {
        System.out.println("Error al listar usuarios: " + e.getMessage());
    }

    return lista;
}
    
public Usuario iniciarSesion(String nombreUsuario, String contrasena) {

    Usuario usuario = null;

    String sql = "SELECT id_usuario, nombre, nombre_usuario, "
            + "correo, id_rol, activo FROM usuarios "
            + "WHERE nombre_usuario = ? AND contrasena = ? AND activo = 1";

    try {
        Connection conexion = Conexion.conectar();

        PreparedStatement consulta = conexion.prepareStatement(sql);

        consulta.setString(1, nombreUsuario);
        consulta.setString(2, contrasena);

        ResultSet resultado = consulta.executeQuery();

        if (resultado.next()) {

            usuario = new Usuario();

            usuario.setIdUsuario(resultado.getInt("id_usuario"));
            usuario.setNombre(resultado.getString("nombre"));
            usuario.setNombreUsuario(resultado.getString("nombre_usuario"));
            usuario.setCorreo(resultado.getString("correo"));
            usuario.setIdRol(resultado.getInt("id_rol"));
            usuario.setActivo(resultado.getBoolean("activo"));
        }

        resultado.close();
        consulta.close();
        conexion.close();

    } catch (SQLException e) {
        System.out.println("Error al iniciar sesión: " + e.getMessage());
    }

    return usuario;
}

}
