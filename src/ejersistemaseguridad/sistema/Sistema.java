package ejersistemaseguridad.sistema;

public class Sistema {
    private String nombreSistema;
    private int intentosFallidos;

    // Constructor

    public Sistema(String nombreSistema){
        this.nombreSistema = nombreSistema;
        intentosFallidos =0;

    }
    public void registarIntentoFallido(){
        intentosFallidos++;
        System.out.println("Numero de registros fallidos"+intentosFallidos);
    }
    public void reiniciarContador(){
        intentosFallidos=0;
        System.out.println("Contador reiniciado");
    }
    public void mostrarEstado(){
        if(intentosFallidos>=3){
            System.out.println("Bloqueado");
        }else{
            System.out.println("no Bloqueado");
        }
    }
}
