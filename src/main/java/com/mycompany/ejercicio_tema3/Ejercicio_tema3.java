/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio_tema3;

/**
 *
 * @author PILARES
 */
public class Ejercicio_tema3 {

    
    
    public static void main(String[] args) {
      
        //Ejercicio 1
        //Primera forma de realizar una operación
        int resultado;
        resultado=(89-8/3)+(56%5);
        System.out.println("resultado=" +resultado);
        
        //segunda forma, asignamos directamente la operación a la variable
        
        int resultado2=(90/3)+(15*2);
        System.out.println("resultado="+resultado2);
        
        //Ejercicio2
        // true and (false or (6!=7 and 8>=4))
        System.out.println("Imprime las siguientes operacion logica");
        System.out.println("true and (false or (6!=7 and 8>=4))");
        System.out.println(true&&(false||(6!=7&&8>4)));
        
        
        
                
        
        
    }
}
