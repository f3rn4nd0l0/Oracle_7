/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.peso_animal;

/**
 *
 * @author ferlo
 */
public class Peso_animal {

    public static void main(String[] args) {
        
        Clase animal1 = new Clase();
        
        Clase animal2 = new Clase(50, 20, 5);
        
        System.out.println("El primer animal tiene una velocidad de: " + animal1.getSpeed());
        System.out.println("El segundo animal tiene una velocidad de: " + animal2.getSpeed());
    }
}
