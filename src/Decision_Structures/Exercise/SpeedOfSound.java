/*12. The Speed of Sound
The following table shows the approximate speed of sound in air,
water, and steel:

Medium                  Speed
Air                 1,100 feet per second
Water               4,900 feet per second
Steel               16,400 feet per second

Write a program that asks the user to enter “air”, “water”,
or “steel”, and the distance that a sound wave will travel in
the medium. The program should then display the amount of
time it will take. You can calculate the amount of time
it takes sound to travel in air with the following formula:
Time = Distance / 1,100
You can calculate the amount of time it takes sound to
travel in water with the following formula:
Time = Distance / 4,900
You can calculate the amount of time it takes sound to
travel in steel with the following formula:
Time = Distance / 16,400
*/

package Decision_Structures.Exercise;

import java.util.Scanner;

public class SpeedOfSound {
    public static void main(String[] args){
        String medium;
        double distance;
        final int AIR = 1100;
        final int WATER = 4900;
        final int STEEL = 16400;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter 'air', 'water' or 'steel': ");
        medium = keyboard.nextLine().toLowerCase();

        System.out.print("Enter the distance of the sound wave: ");
        distance = keyboard.nextDouble();

        switch (medium){
            case "air":
                double airTime =  distance / AIR;
                System.out.printf("Time taken for sound " +
                        "to travel in air: %.2f seconds%n"
                        ,airTime);
                break;

            case "water":
                double waterTime = distance / WATER;
                System.out.printf("Time taken for sound " +
                        "to travel in water: %.2f seconds%n",
                        waterTime);
                break;

            case "steel":
                double steelTime = distance / STEEL;
                System.out.printf("Time taken for sound " +
                        "to travel in steel: %.2f seconds%n",
                        steelTime);
                break;

            default:
                System.out.println("Enter 'air', 'water' or " +
                        "'steel'.");
        }
    }
}
