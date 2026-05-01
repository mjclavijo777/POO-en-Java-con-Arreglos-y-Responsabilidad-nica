
package com.mycompany.ejercicio3;

import java.util.ArrayList;

public class Inventario {

private ArrayList<Producto> lista=new ArrayList<>();

    public void agregar(Producto produ){
        lista.add(produ);
    }


public void mostrarmayores(double valor){
    for(Producto p : lista){
        if(p.getPrecio()> valor){
            
            System.out.println("Nombre:"+p.getNombre()+"Precio:"+p.getPrecio());
        }
        
    }
}


}
