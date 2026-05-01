
package com.mycompany.ejercicio8;

/* Desarrolle un sistema de búsqueda de estudiantes. Cree una clase para el estudiante (nombre)
y otra clase encargada de buscar un estudiante dentro de un arreglo. El sistema debe indicar si el
estudiante existe o no.

 */
public class Ejercicio8 {

    public static void main(String[] args) {
       
        Estudiante[] estudiantes={new Estudiante("Ana"),new Estudiante("juan")};
        
        Buscares busc = new Buscares();
        
        boolean resultado = busc.buscar(estudiantes, "Ana");
        
        
        if(resultado == true){
        System.out.println("El estudiante existe");
    } else {
     System.out.println("El estudiante no existe");
    }
        
    }
}
