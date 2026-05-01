
package com.mycompany.ejercicio7;


public class Libro {
    private String titulo;
    private boolean disponible;
    
    
public Libro(String titulo, boolean disponible){
    this.titulo=titulo;
    this.disponible=disponible;
}    
    
public String getTitulo(){
    return titulo;
}

public boolean getDisponible(){
    return disponible;
}

}
