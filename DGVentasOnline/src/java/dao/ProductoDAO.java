
package dao;

/**
 *
 * @author Edgar Guzman
 */

import modelo.Producto;
import util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public List<Producto> listar() {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos WHERE disponible = 1";

        try {
            Connection conexion = Conexion.conectar();
            PreparedStatement consulta = conexion.prepareStatement(sql);
            ResultSet resultado = consulta.executeQuery();

            while (resultado.next()) {

                Producto producto = new Producto();

                producto.setIdProducto(resultado.getInt("id_producto"));
                producto.setNombre(resultado.getString("nombre"));
                producto.setDescripcion(resultado.getString("descripcion"));
                producto.setPrecio(resultado.getDouble("precio"));
                producto.setImagenUrl(resultado.getString("imagen_url"));
                producto.setDisponible(resultado.getBoolean("disponible"));
                producto.setIdCategoria(resultado.getInt("id_categoria"));

                lista.add(producto);
            }

            resultado.close();
            consulta.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al listar productos: " + e.getMessage());
        }

        return lista;
    }

    public List<Producto> listarTodos() {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos";

        try {
            Connection conexion = Conexion.conectar();
            PreparedStatement consulta = conexion.prepareStatement(sql);
            ResultSet resultado = consulta.executeQuery();

            while (resultado.next()) {

                Producto producto = new Producto();

                producto.setIdProducto(resultado.getInt("id_producto"));
                producto.setNombre(resultado.getString("nombre"));
                producto.setDescripcion(resultado.getString("descripcion"));
                producto.setPrecio(resultado.getDouble("precio"));
                producto.setImagenUrl(resultado.getString("imagen_url"));
                producto.setDisponible(resultado.getBoolean("disponible"));
                producto.setIdCategoria(resultado.getInt("id_categoria"));

                lista.add(producto);
            }

            resultado.close();
            consulta.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al listar todos los productos: " + e.getMessage());
        }

        return lista;
    }

    public boolean guardar(Producto producto) {

        String sql = "INSERT INTO productos "
                + "(nombre, descripcion, precio, imagen_url, disponible, id_categoria) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection conexion = Conexion.conectar();
            PreparedStatement consulta = conexion.prepareStatement(sql);

            consulta.setString(1, producto.getNombre());
            consulta.setString(2, producto.getDescripcion());
            consulta.setDouble(3, producto.getPrecio());
            consulta.setString(4, producto.getImagenUrl());
            consulta.setBoolean(5, producto.isDisponible());
            consulta.setInt(6, producto.getIdCategoria());

            int resultado = consulta.executeUpdate();

            consulta.close();
            conexion.close();

            return resultado > 0;

        } catch (SQLException e) {
            System.out.println("Error al guardar producto: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Producto producto) {

        String sql = "UPDATE productos SET nombre = ?, descripcion = ?, "
                + "precio = ?, imagen_url = ?, disponible = ?, "
                + "id_categoria = ? WHERE id_producto = ?";

        try {
            Connection conexion = Conexion.conectar();
            PreparedStatement consulta = conexion.prepareStatement(sql);

            consulta.setString(1, producto.getNombre());
            consulta.setString(2, producto.getDescripcion());
            consulta.setDouble(3, producto.getPrecio());
            consulta.setString(4, producto.getImagenUrl());
            consulta.setBoolean(5, producto.isDisponible());
            consulta.setInt(6, producto.getIdCategoria());
            consulta.setInt(7, producto.getIdProducto());

            int resultado = consulta.executeUpdate();

            consulta.close();
            conexion.close();

            return resultado > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    public Producto buscarPorId(int idProducto) {

        Producto producto = null;

        String sql = "SELECT * FROM productos WHERE id_producto = ?";

        try {
            Connection conexion = Conexion.conectar();
            PreparedStatement consulta = conexion.prepareStatement(sql);

            consulta.setInt(1, idProducto);

            ResultSet resultado = consulta.executeQuery();

            if (resultado.next()) {

                producto = new Producto();

                producto.setIdProducto(resultado.getInt("id_producto"));
                producto.setNombre(resultado.getString("nombre"));
                producto.setDescripcion(resultado.getString("descripcion"));
                producto.setPrecio(resultado.getDouble("precio"));
                producto.setImagenUrl(resultado.getString("imagen_url"));
                producto.setDisponible(resultado.getBoolean("disponible"));
                producto.setIdCategoria(resultado.getInt("id_categoria"));
            }

            resultado.close();
            consulta.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al buscar producto: " + e.getMessage());
        }

        return producto;
    }
    
    public boolean eliminar(int idProducto) {

    String sql = "DELETE FROM productos WHERE id_producto = ?";

    try {
        Connection conexion = Conexion.conectar();

        PreparedStatement consulta = conexion.prepareStatement(sql);

        consulta.setInt(1, idProducto);

        int resultado = consulta.executeUpdate();

        consulta.close();
        conexion.close();

        return resultado > 0;

    } catch (SQLException e) {
        System.out.println("Error al eliminar producto: " + e.getMessage());
        return false;
    }
}

}
