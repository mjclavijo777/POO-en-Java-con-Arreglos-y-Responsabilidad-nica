package com.mycompany.ejercicio6;

public class Buscarmayor {

 public Persona encntrarmayor(Persona[] personas){
   Persona mayor = personas[0];

   for(Persona p : personas){
     if(p.getEdad() > mayor.getEdad()){
         mayor = p;
            }
        }

        return mayor;
    }
}
