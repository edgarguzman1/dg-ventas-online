
package dao;

/**
 *
 * @author Edgar Guzman
 */

import modelo.Rol;
import util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RolDAO {
    
    public List<Rol> listar() {

    List<Rol> lista = new ArrayList<>();

    String sql = "SELECT * FROM roles";

    try {
        Connection conexion = Conexion.conectar();
        PreparedStatement consulta = conexion.prepareStatement(sql);
        ResultSet resultado = consulta.executeQuery();

        while (resultado.next()) {

            Rol rol = new Rol();

            rol.setIdRol(resultado.getInt("id_rol"));
            rol.setNombre(resultado.getString("nombre"));
            rol.setDescripcion(resultado.getString("descripcion"));

            lista.add(rol);
        }

        resultado.close();
        consulta.close();
        conexion.close();

    } catch (SQLException e) {
        System.out.println("Error al listar roles: " + e.getMessage());
    }

    return lista;
}
    
}
