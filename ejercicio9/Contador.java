package com.mycompany.ejercicio9;

public class Contador {

public int contar(Numero[] numeros){
   int conteo = 0;

   for(Numero n : numeros){
    if(n.getValor() > 10){
     conteo = conteo + 1;
    }
  }

        return conteo;
   }
}

