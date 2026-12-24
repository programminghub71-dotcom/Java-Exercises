/*2. Distance Traveled
The distance a vehicle travels can be calculated as follows:
Distance = Speed * Time
For example, if a train travels 40 miles-per-hour for three hours,
the distance traveled is 120 miles.
Write a program that asks for the speed of a vehicle
(in miles-per-hour) and the number of hours it has traveled.
It should use a loop to display the distance a vehicle has
traveled for each hour of a time period specified by the user.
For example, if a vehicle is traveling at 40 mph for a three-hour
time period, it should display a report similar to the
one that follows:
Hour        Distance Traveled
---------   -----------------
  1             40
  2             80
  3             120
Input Validation: Do not accept a negative number for speed
and do not accept any value less than 1 for time traveled.
*/
package Repetition_Structures.Exercises;

import java.util.Scanner;

/**This program calculate the distance
 *traveled by a vehicle.*/
public class DistanceTraveled {
    public static void main(String[] args){
        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //getting vehicle speed and number of hours
        System.out.print("Enter vehicle speed in miles-per-hour: ");
        int speed = keyboard.nextInt();

        System.out.print("Enter number of hours traveled: ");
        int hours = keyboard.nextInt();

        //validate speed and time
        while (speed < 0){
            System.out.print("Speed cannot be negative. " +
                    "Enter again: ");
            speed = keyboard.nextInt();
        }

        while (hours < 1){
            System.out.print("Hours must be at least 1. " +
                    "Enter again: ");
            hours = keyboard.nextInt();
        }

        //loop condition
        System.out.println("Hour \t Distance Traveled");
        System.out.println("__________________________");
        for (int time = 1; time <= hours; time++){
            //distance calculation
            int distance = speed * time;
            System.out.println(time + "\t\t\t\t" + distance);
        }

    }
}
