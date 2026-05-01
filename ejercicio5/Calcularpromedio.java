
package com.mycompany.ejercicio5;


public class Calcularpromedio {

public double calcularsuma(Numero[] numero){
    double suma =0;
    
    for(Numero n : numero){
        suma = suma + n.getValor();
    }
    return suma;
}
    

}
