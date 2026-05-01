package com.mycompany.ejercicio1;


import java.util.ArrayList;


public class Arreglopers {
    private ArrayList<Persona> lista =new ArrayList<>();
    
    public void agregar(Persona pers){
        lista.add(pers);
       
    }
    
    public void mostrar(){
        System.out.println("Personas registradas");
        
        for (Persona p : lista ){
            System.out.println("Nombre:"+ p.getNombre()+"|Edad:"+ p.getEdad() );
        }
        
        
        
    }
}
