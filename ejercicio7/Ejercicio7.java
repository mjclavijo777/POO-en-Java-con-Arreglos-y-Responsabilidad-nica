

package com.mycompany.ejercicio7;

/*Implemente un sistema de biblioteca. Cree una clase para representar libros (título y estado de
disponibilidad) y otra clase que administre un arreglo de libros. El sistema debe mostrar los libros
disponibles.
 */
public class Ejercicio7 {

    public static void main(String[] args) {
        
    Biblioteca biblio=new Biblioteca();

biblio.agregar(new Libro("Harry potter", true));
biblio.agregar(new Libro ("El quijote", false));   
        

biblio.mostrarDisponbles();

      
    }
}
