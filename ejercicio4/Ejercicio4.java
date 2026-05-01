package com.mycompany.ejercicio4;

/*Desarrolle un programa para registrar mascotas. Cree una clase para la mascota (nombre y tipo)
y otra clase que filtre mascotas según su tipo. El sistema debe mostrar únicamente las mascotas
de un tipo específico.
 */
public class Ejercicio4 {

    public static void main(String[] args) {
        
        Registomasc registro=new Registomasc();
        
        registro.agregar(new Mascota("thor","gato"));
        
        
        
        
        
        registro.mostartipo("gato");
    }
}
