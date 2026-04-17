package ejerusuario.interfaz;

import ejerusuario.negocio.Usuario;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Usuario usuario1= new Usuario();
        usuario1.setNombreUsuario("Jordan");
        usuario1.setCorreo("jordan.gmail.com");
        usuario1.setContrasena("123456789");
        usuario1.mostrarDatos();



        Usuario usuario2= new Usuario();
        usuario2.setNombreUsuario("Pedro");
        usuario2.setCorreo("pedro.com");
        usuario2.setContrasena("1234");
        usuario2.mostrarDatos();


    }

}