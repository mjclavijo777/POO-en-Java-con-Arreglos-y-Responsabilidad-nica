
package com.mycompany.ejercicio6;

/*Construya un programa que permita encontrar la persona con mayor edad. Utilice una clase
para representar la persona y otra clase que recorra un arreglo de personas y determine cuál es la
de mayor edad.
 */
public class Ejercicio6 {
    public static void main(String[] args) {

    Persona[] personas = {new Persona("Ana", 25), new Persona("Carlos", 32)};

   Buscarmayor busc = new Buscarmayor();

   Persona mayor = busc.encntrarmayor(personas);

    System.out.println("La persona mayor es: " + mayor.getNombre() + " | Edad: " + mayor.getEdad());
    }
}
