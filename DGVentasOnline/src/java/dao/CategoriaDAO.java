
package dao;

/**
 *
 * @author Edgar Guzman
 */

import modelo.Categoria;
import util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {
    
    public List<Categoria> listar() {

    List<Categoria> lista = new ArrayList<>();

    String sql = "SELECT * FROM categorias";

    try {
        Connection conexion = Conexion.conectar();
        PreparedStatement consulta = conexion.prepareStatement(sql);
        ResultSet resultado = consulta.executeQuery();

        while (resultado.next()) {

            Categoria categoria = new Categoria();

            categoria.setIdCategoria(resultado.getInt("id_categoria"));
            categoria.setNombre(resultado.getString("nombre"));
            categoria.setDescripcion(resultado.getString("descripcion"));
            categoria.setActiva(resultado.getBoolean("activa"));

            lista.add(categoria);
        }

        resultado.close();
        consulta.close();
        conexion.close();

    } catch (SQLException e) {
        System.out.println("Error al listar categorías: " + e.getMessage());
    }

    return lista;
    
    
}
    public boolean guardar(Categoria categoria) {

    String sql = "INSERT INTO categorias (nombre, descripcion, activa) "
               + "VALUES (?, ?, ?)";

    try {
        Connection conexion = Conexion.conectar();

        PreparedStatement consulta = conexion.prepareStatement(sql);

        consulta.setString(1, categoria.getNombre());
        consulta.setString(2, categoria.getDescripcion());
        consulta.setBoolean(3, categoria.isActiva());

        int resultado = consulta.executeUpdate();

        consulta.close();
        conexion.close();

        return resultado > 0;

    } catch (SQLException e) {
        System.out.println("Error al guardar categoría: " + e.getMessage());
        return false;
    }
}
    
public boolean cambiarEstado(int idCategoria, boolean activa) {

    String sql = "UPDATE categorias SET activa = ? "
               + "WHERE id_categoria = ?";

    try {
        Connection conexion = Conexion.conectar();

        PreparedStatement consulta = conexion.prepareStatement(sql);

        consulta.setBoolean(1, activa);
        consulta.setInt(2, idCategoria);

        int resultado = consulta.executeUpdate();

        consulta.close();
        conexion.close();

        return resultado > 0;

    } catch (SQLException e) {
        System.out.println("Error al cambiar estado de categoría: "
                + e.getMessage());
        return false;
    }
}

public boolean actualizar(Categoria categoria) {

    String sql = "UPDATE categorias SET nombre = ?, "
               + "descripcion = ? WHERE id_categoria = ?";

    try {
        Connection conexion = Conexion.conectar();

        PreparedStatement consulta = conexion.prepareStatement(sql);

        consulta.setString(1, categoria.getNombre());
        consulta.setString(2, categoria.getDescripcion());
        consulta.setInt(3, categoria.getIdCategoria());

        int resultado = consulta.executeUpdate();

        consulta.close();
        conexion.close();

        return resultado > 0;

    } catch (SQLException e) {
        System.out.println("Error al actualizar categoría: "
                + e.getMessage());
        return false;
    }
}

public Categoria buscarPorId(int idCategoria) {

    Categoria categoria = null;

    String sql = "SELECT * FROM categorias WHERE id_categoria = ?";

    try {
        Connection conexion = Conexion.conectar();

        PreparedStatement consulta = conexion.prepareStatement(sql);
        consulta.setInt(1, idCategoria);

        ResultSet resultado = consulta.executeQuery();

        if (resultado.next()) {

            categoria = new Categoria();

            categoria.setIdCategoria(
                    resultado.getInt("id_categoria"));

            categoria.setNombre(
                    resultado.getString("nombre"));

            categoria.setDescripcion(
                    resultado.getString("descripcion"));

            categoria.setActiva(
                    resultado.getBoolean("activa"));
        }

        resultado.close();
        consulta.close();
        conexion.close();

    } catch (SQLException e) {
        System.out.println("Error al buscar categoría: "
                + e.getMessage());
    }

    return categoria;
}

}
