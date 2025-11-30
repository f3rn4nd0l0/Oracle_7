/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.fishoracle7;

import static mx.edu.itses.electricidad.aflda.fishoracle7.Fish.nicestFish;

/**
 *
 * @author ferlo
 */
public class FishOracle7 {

    public static void main(String[] args) {
        
        Fish Amber = new Fish("AngelFish", 5);
        Fish James = new Fish("Guppy", 3);
        
        Fish nice = nicestFish(Amber, James);
        System.out.println("El más amigable es: " + nice.typeOfFish);
    }
}
