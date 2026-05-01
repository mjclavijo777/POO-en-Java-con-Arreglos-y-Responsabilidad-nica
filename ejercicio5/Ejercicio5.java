
package com.mycompany.ejercicio5;

/*Diseñe una solución para trabajar con números. Cree una clase que represente un número y
otra que se encargue de calcular la suma de un arreglo de números. El sistema debe mostrar la
suma total.
 */
public class Ejercicio5 {

    public static void main(String[] args) {
        
    Calcularpromedio calpro=new Calcularpromedio();
        
    Numero[] numeros = {new Numero(10), new Numero(20)};
    
    calpro.calcularsuma(numeros);
    
    double resultado = calpro.calcularsuma(numeros);
    System.out.println("Suma total: " + resultado);
    
    
    }
}
