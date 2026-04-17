package ejerregistroip.interfaz;

import ejerregistroip.registro.Registro;

public class Main {
    public static void main(String[] args) {

        Registro registro1 = new Registro("164.43.2.2","12:22",true);
        registro1.mostrarEstado();
        Registro registro2 = new Registro();
        registro2.setDireccionIp("100.100.0.0");
        registro2.setHoradeacceso("08:30");
        registro2.setPermitida(false);
        registro2.mostrarEstado();

        Registro registro3 = new Registro("122.22.2","4.59",false);
        registro3.mostrarEstado();

    }

}
