/*9. Distance Traveled Modification
The distance a vehicle travels can be calculated as follows:
Distance = Speed * Time
Write a method named distance that accepts a vehicle’s speed
and time as arguments, and returns the distance the vehicle
has traveled. Modify the “Distance Traveled” program you
wrote in Chapter 4 (Programming Challenge 2) to use the method.
*/

package Methods.Exercise;

import java.util.Scanner;

public class DistanceTraveled {
    private static final Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args){
        //calling methods
        //asking for speed and time
        System.out.print("Enter the vehicle speed in miles-per-hour: ");
        double speed = keyboard.nextDouble();

        System.out.print("Enter the time traveled by the vehicle: ");
        double time = keyboard.nextDouble();

        //calling distance
        double getDistance = distance(speed, time);
        System.out.println("The distance taken by the vehicle " +
                        "is " + getDistance + " meters.");
    }

    /**The distance method accept speed and time as
     *arguments and return the distance the vehicle
     *has traveled.
     *@param speed speed of vehicle.
     *@param time time taken by vehicle.
     *@return distance */
    public static double distance(double speed, double time){
        return speed * time;
    }
}
