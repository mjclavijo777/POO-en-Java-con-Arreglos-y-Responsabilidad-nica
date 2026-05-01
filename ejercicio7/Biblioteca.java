
package com.mycompany.ejercicio7;
import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Libro> lista=new ArrayList<>();

public void agregar(Libro libro){
    lista.add(libro);
    
    
}


public void mostrarDisponbles(){
    for(Libro l : lista){
        if(l.getDisponible()){
            System.out.println("Titulo: "+l.getTitulo());
        }
    }
}

    
}
