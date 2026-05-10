package menu;
import proceso.Usuario;

public class MainUsuario {
    public static void main(String[] args) {
        Usuario[] lista = new Usuario[2];

        lista[0] = new Usuario();
        lista[0].setNombreUsuario("jair");
        lista[0].setCorreo("je@hotmail.com");
        lista[0].setContrasena("clave12345");

        lista[1] = new Usuario();
        lista[1].setNombreUsuario("jordany");
        lista[1].setCorreo("jq@gmail.com");
        lista[1].setContrasena("contraseña");

        System.out.println("Listado Completo");
        for (int i = 0; i < lista.length; i++) {
            lista[i].mostrarDatos();
        }
    }
}