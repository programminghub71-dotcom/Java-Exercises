/*9. Miles-per-Gallon
A car’s miles-per-gallon (MPG) can be calculated
with the following formula:
MPG = Miles driven / Gallons of gas used
Write a program that asks the user for the number of miles driven
and the gallons of gas used.
It should calculate the car’s miles-per-gallon and
display the result on the screen.
*/
package Java_Fundamentals.Exercises;

import java.util.Scanner;

public class MilesPerGallon {
    public static void main(String[] args){
        double milesDriven, gallonsOfGas;
        double miles_per_gallon;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of miles driven: ");
        milesDriven = input.nextDouble();

        System.out.print("Enter gallons of gas used: ");
        gallonsOfGas = input.nextDouble();

        miles_per_gallon = milesDriven / gallonsOfGas;

        System.out.println("Car's miles-per-gallon is: "
                + miles_per_gallon);
    }
}
