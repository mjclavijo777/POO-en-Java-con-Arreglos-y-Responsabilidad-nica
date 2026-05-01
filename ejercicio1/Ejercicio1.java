
package com.mycompany.ejercicio1;

/* Diseñe un sistema para gestionar personas utilizando dos clases. Una clase debe representar a
la persona (nombre y edad) y otra debe encargarse de administrar un arreglo de personas. El
sistema debe permitir agregar y mostrar todas las personas registradas*/


public class Ejercicio1 {

    public static void main(String[] args) {
        
        Arreglopers gestor = new Arreglopers();
        
        
        gestor.agregar(new Persona("Ana", 25));
        
        
        gestor.mostrar();
        
        
        
    }
}
