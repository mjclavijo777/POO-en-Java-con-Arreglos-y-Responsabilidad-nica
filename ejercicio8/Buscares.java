
package com.mycompany.ejercicio8;

public class Buscares {
    
    public boolean buscar(Estudiante[] estudiantes, String nombre){
        for(Estudiante e : estudiantes){
            if(e.getNombre().equals(nombre)){
                return true;
            }
        }
        
    return false;
   
    }   
}
