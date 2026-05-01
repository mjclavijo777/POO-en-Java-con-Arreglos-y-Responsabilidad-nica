/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio9;

/*Diseñe un programa que permita contar números mayores a un valor dado. Utilice una clase
para representar números y otra clase que recorra un arreglo y realice el conteo. El sistema debe
mostrar cuántos números son mayores a 10.

 */
public class Ejercicio9 {

    public static void main(String[] args) {
    
      Numero[] numeros = {new Numero(20), new Numero(30)};
      
        Contador cont=new Contador();
        
        
        
  int resultado = cont.contar(numeros);
    System.out.println("Numeros mayores a 10: " + resultado);
    
    
    
    }
    
}
