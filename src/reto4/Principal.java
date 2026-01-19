/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package reto4;


/**
 *
 * @author btrod
 */
public class Principal {
    
    public static void main(String[] args) {
       
        System.out.println("Introducimos la hora 11:30");
        Hora prueba = new Hora(11,30);
        
        for(int i = 0; i<40; i++){
            prueba.inc();
        }
        
        System.out.println("Tras 40 minutos son las " + prueba.toString());
        
        prueba.setHora(20);
        System.out.println("Despues de cambiar la hora a 20 son las: " + prueba.toString() );
        
        System.out.println("Introducimos la hora 11:30");
        Hora prueba2 = new Hora12();
        prueba2.setHora(11);
        prueba2.setMinutos(30);
        
        for(int i = 0; i<40; i++){
            prueba2.inc();
        }
        
        System.out.println("Tras 40 minutos son las " + prueba2.toString());
        
        prueba2.setHora(20);
        System.out.println("Despues de cambiar la hora a 20 son las: " + prueba2.toString() );
        
    }

}
