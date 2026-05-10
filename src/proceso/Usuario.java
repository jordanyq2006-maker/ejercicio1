package proceso;

public class Usuario {
    private String nombreUsuario;
    private String correo;
    private String contrasena;

    public void setNombreUsuario(String nombre) { this.nombreUsuario = nombre; }
    public void setCorreo(String correo) { this.correo = correo; }

    public void setContrasena(String password) {
        if (password.length() >= 8) {
            this.contrasena = password;
        } else {
            System.out.println("Error: Contraseña muy corta.");
        }
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombreUsuario + " | Email: " + correo);
    }
}