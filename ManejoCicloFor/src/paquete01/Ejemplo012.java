/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */package paquete01;

public class Ejemplo012 {

    public static void main(String[] args) {
        int suma = 0;
        String mensajeFinal = "";

        mensajeFinal = mensajeFinal + "Ciclo con incremente de contador de 5 en 5\n";
        for (int i = 0; i < 10; i += 5) {
            mensajeFinal = mensajeFinal + i + "\n";
            suma += i;
        }

        mensajeFinal = mensajeFinal + "Ciclo con incremente de contador de 3 en 3\n";
        for (int i = 0; i < 10; i += 3) {
            mensajeFinal = mensajeFinal + i + "\n";
            suma += i;
        }

        mensajeFinal = mensajeFinal + "Suma total de los números incluidos: " + suma + "\n";

        System.out.printf("%s", mensajeFinal);
    }

}
