package ejerusuario.negocio;

public class Usuario {
    private String nombreUsuario;
    private String correo;
    private String contrasena;

    // constructor con parametros

    public Usuario(String nombreUsuario, String correo, String contrasena){
        this.nombreUsuario= nombreUsuario;
        this.correo= correo;
        this.contrasena = contrasena;

    }
    public Usuario(){

    }
 // metodo get
    public String getNombreUsuario() {
        return nombreUsuario;
    }
    public String getContrasena() {
        return contrasena;
    }
    public String getCorreo(){
        return correo;
    }
    //metodo set
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }


    public void setContrasena(String contrasena) {
        if(contrasena.length()>=8){
            this.contrasena = contrasena;
            System.out.println(" Contraseña agregada con exito");
        }
        else{
            System.out.println("La contraseña debe tener al menos 8 caracteres");
        }
    }

    public void mostrarDatos(){
        System.out.println("Nombre:"+nombreUsuario);
        System.out.println("correo:"+correo);
        System.out.println("Contrasena"+contrasena);
    }
}
