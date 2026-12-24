/*5. Mass and Weight
Scientists measure an object’s mass in kilograms
and its weight in Newtons.
If you know the amount of mass that an object has,
you can calculate its weight, in Newtons, with the
following formula:
Weight = Mass * 9.8
Write a program that asks the user to enter an object’s mass,
and then calculate its weight.
If the object weighs more than 1,000 Newtons,
display a message indicating that it is too heavy.
If the object weighs less than 10 Newtons,
display a message indicating that the object is too light.
*/
package Decision_Structures.Exercise;

import java.util.Scanner;

public class MassAndWeight {
    public static void main(String[] args){
        double mass, weight;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the object mass in kg: ");
        mass = keyboard.nextDouble();

        weight = mass * 9.8;
        System.out.printf("Weight: %.2f Newtons%n", weight);

        if (weight > 1000)
            System.out.println("It is too heavy");
        else if (weight < 10)
            System.out.println("It is too light");
    }
}
