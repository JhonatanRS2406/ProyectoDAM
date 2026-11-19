package com.udh.tarea4.model;

public class MotorSrs {

    public static int calcularDiasProximoRepaso(int intervaloActual, int botonPulsado, String dificultad) {
        int dias = 1;

        if (botonPulsado == 1) {
            dias = 1;
        } else if (botonPulsado == 2) {
            dias = intervaloActual + 1;
        } else if (botonPulsado == 3) {
            dias = intervaloActual + 3;
        } else if (botonPulsado == 4) {
            dias = intervaloActual + 5;
        }


        if (dificultad != null && dificultad.contains("Intensivo")) {
            if (dias > 1) {
                dias = dias - 1;
            }
        }

        return dias;
    }
}