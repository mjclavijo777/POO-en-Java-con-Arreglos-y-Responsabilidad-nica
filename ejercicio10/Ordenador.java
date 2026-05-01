package com.mycompany.ejercicio10;

public class Ordenador {

public Numero[] ordenar(Numero[] numeros){
    for(int i = 0; i < numeros.length - 1; i++){
     for(int j = 0; j < numeros.length - 1; j++){
        if(numeros[j].getValor() > numeros[j+1].getValor()){
           Numero temp = numeros[j];
           numeros[j] = numeros[j+1];
           numeros[j+1] = temp;
           }
     }
   }
    return numeros;
  }
}