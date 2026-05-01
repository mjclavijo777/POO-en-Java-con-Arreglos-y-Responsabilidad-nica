/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio10;

/*Construya un programa que ordene un conjunto de números. Cree una clase para representar
números y otra clase encargada de ordenar un arreglo de menor a mayor utilizando un algoritmo
básico.
 */
public class Ejercicio10 {

    public static void main(String[] args) {
        Numero[] numeros ={new Numero(60), new Numero(20), new Numero(40)};
       
        Ordenador orde=new Ordenador();
        
        Numero[] resultado = orde.ordenar(numeros);
        
        for(Numero n : resultado){
            System.out.println(n.getValor());
        }
        
        
    }
}
