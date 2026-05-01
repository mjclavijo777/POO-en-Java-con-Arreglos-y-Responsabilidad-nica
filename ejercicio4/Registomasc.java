
package com.mycompany.ejercicio4;

import java.util.ArrayList;

public class Registomasc {

private ArrayList<Mascota> lista=new ArrayList<>();

public void agregar(Mascota masc){
    lista.add(masc);
}

 public void mostartipo(String tipo){
     for(Mascota m : lista){
         if(m.getTipo().equals(tipo)){
             System.out.println("Nombre"+m.getNombre()+"Tipo:"+m.getTipo());
         }
     }


}
}