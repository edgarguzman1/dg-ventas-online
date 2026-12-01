
package modelo;

/**
 *
 * @author Edgar Guzman
 */
public class Usuario {
    
    private int idUsuario;
    private String nombre;
    private String nombreUsuario;
    private String contrasena;
    private String correo;
    private int idRol;
    private boolean activo;
    
    public Usuario() {

}
    
    public Usuario(int idUsuario, String nombre, String nombreUsuario,
        String contrasena, String correo, int idRol, boolean activo) {

    this.idUsuario = idUsuario;
    this.nombre = nombre;
    this.nombreUsuario = nombreUsuario;
    this.contrasena = contrasena;
    this.correo = correo;
    this.idRol = idRol;
    this.activo = activo;
}
    
    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getIdRol() {
        return idRol;
    }

    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
}
