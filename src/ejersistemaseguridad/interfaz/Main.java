package ejersistemaseguridad.interfaz;

import ejersistemaseguridad.sistema.Sistema;

public class Main {
    public static void main(String[] args) {

        Sistema sistema1 = new Sistema("Banco Pichincha");

        sistema1.registarIntentoFallido();
        sistema1.registarIntentoFallido();
        sistema1.mostrarEstado();
        sistema1.registarIntentoFallido();
        sistema1.mostrarEstado();
        sistema1.reiniciarContador();
        sistema1.mostrarEstado();
        sistema1.registarIntentoFallido();

    }
}
