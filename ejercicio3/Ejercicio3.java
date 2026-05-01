

package com.mycompany.ejercicio3;

/*Implemente un sistema de inventario usando dos clases: una para representar productos
(nombre y precio) y otra para administrar un arreglo de productos. El sistema debe mostrar los
productos cuyo precio sea mayor a un valor ingresado.
 */
public class Ejercicio3 {

    public static void main(String[] args) {
        
        Inventario inventario=new Inventario();
        
        
        inventario.agregar(new Producto("pera" ,300000));
        
        
        
        System.out.println("Produuctos con precio mayor a 200000");
        inventario.mostrarmayores(200000);
    }
}
