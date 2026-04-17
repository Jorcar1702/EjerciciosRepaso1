package ejerregistroip.registro;

public class Registro {
    private String direccionIp;
    private String horadeacceso;
    private boolean permitida;

// constructor
    public Registro(){

    }
    public Registro(String direccionIp,String horadeacceso, boolean permitida){
        this.direccionIp = direccionIp;
        this.horadeacceso = horadeacceso;
        this.permitida = permitida;

    }

    public String getDireccionIp() {
        return direccionIp;
    }

    public String getHoradeacceso() {
        return horadeacceso;
    }

    public boolean isPermitida() {
        return permitida;
    }

    public void setDireccionIp(String direccionIp) {
        this.direccionIp = direccionIp;
    }

    public void setHoradeacceso(String horadeacceso) {
        this.horadeacceso = horadeacceso;
    }

    public void setPermitida(boolean permitida) {
        this.permitida = permitida;
    }
    public void mostrarEstado(){
        System.out.println("ip:"+direccionIp);
        System.out.println("hora de acceso:"+horadeacceso);
        if(permitida){
            System.out.println("Acceso permitido");
        }else{
            System.out.println("Acceso no permitido");
        }
    }
}
