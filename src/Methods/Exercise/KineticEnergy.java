/*12. Kinetic Energy
In physics, an object that is in motion is said to
have kinetic energy. The following formula can be used
to determine a moving object’s kinetic energy:
KE = ½ mv2
The variables in the formula are as follows:
KE is the kinetic energy, m is the object’s mass
in kilograms, and v is the object’s velocity, in meters per second.
Write a method named kineticEnergy that accepts an object’s mass
(in kilograms) and velocity (in meters per second) as arguments.
The method should return the amount of kinetic energy that
the object has. Demonstrate the method by calling it in a
program that asks the user to enter values for mass and velocity.
*/
package Methods.Exercise;

import java.util.Scanner;

public class KineticEnergy {

    private static final Scanner keyboard = new Scanner(System.in);
    public static void main(String[] args){
        //calling methods
        System.out.print("Enter the object mass in (kilogram): ");
        double mass = keyboard.nextDouble();

        System.out.print("Enter the object velocity in " +
                "(meter per seconds): ");
        double velocity = keyboard.nextDouble();

        double movingObjectKineticEnergy = kineticEnergy(mass, velocity);
        System.out.printf("The kinetic energy of the moving object is " +
                "%.2f joules(J)%n", movingObjectKineticEnergy);
    }

    /**The kineticEnergy method accept an object mass
     *and velocity as argument and return the amount
     *of kinetic energy that the object has.
     *@param mass mass in kilograms.
     *@param velocity velocity in meter per seconds.
     *@return kinetic energy*/
    public static double kineticEnergy(double mass,
                                       double velocity){
        return 0.5 * mass * Math.pow(velocity, 2);
    }
}
