package Repetition_Structures;

import java.util.Random;
import java.util.Scanner;

/**This program stimulate the rolling of dice
 *using the Random class object.*/
public class RollDiceRandom {
    public static void main(String[] args){
        String again = "y"; //loop control
        int die1, die2; //dice variables

        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //random class object
        Random rand = new Random();

        //dice rolling stimulation
        while (again.equalsIgnoreCase("y")){
            System.out.println("Rolling the dice...");
            die1 = rand.nextInt(6) + 1;
            die2 = rand.nextInt(6) + 1;
            System.out.println("Their values are:");
            System.out.println(die1 + " " + die2);

            System.out.print("Roll them again (y = yes)? ");
            again = keyboard.nextLine();

        }
    }
}
