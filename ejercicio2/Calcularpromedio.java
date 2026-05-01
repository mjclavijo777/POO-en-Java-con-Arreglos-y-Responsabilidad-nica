package com.mycompany.ejercicio2;

public class Calcularpromedio {

    public double calcular(Estudiante estudiante){
        double suma = 0;

        for(double nota : estudiante.getNotas()){
            suma = suma + nota;
        }

        double promedio = suma / estudiante.getNotas().length;

        return promedio;
    }

}
