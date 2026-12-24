/*Designing a Program with a while Loop
A project currently underway at Chemical Labs, Inc.,
requires that a substance be continually heated in a vat.
A technician must check the substance’s temperature every
15 minutes. If the substance’s temperature does not exceed
102.5 degrees Celsius, then the technician does nothing.
However, if the temperature is greater than 102.5 degrees Celsius,
the technician must turn down the vat’s thermostat,
wait 5 minutes, and check the temperature again.

The technician repeats these steps until the temperature
does not exceed 102.5 degrees Celsius. The director of engineering
has asked you to write a program that guides the technician
through this process.
Here is the algorithm:
1. Prompt the user to enter the substance’s temperature.
2. Repeat the following steps as long as the temperature
is greater than 102.5 degrees Celsius:
(a) Tell the technician to turn down the thermostat,
wait 5 minutes, and check the temperature again.
(b) Prompt the user to enter the substance’s temperature.
3. After the loop finishes, tell the technician that
the temperature is acceptable and to check it again in 15 minutes.
*/
package Repetition_Structures;

import java.util.Scanner;

/**This program assists a technician in the process
 * of checking a substance's temperature*/

public class CheckTemperature {
    public static void main(String[] args){
        // maximum temperature and
        // temperature to hold
        final double MAX_TEMP = 102.5;
        double temperature;

        //scanner for keyboard input for temperature
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the substance's temperature in " +
                "Celsius: ");
        temperature = keyboard.nextDouble();

        //repeating temperature as long as
        //is greater than maximum temperature
        while (temperature > MAX_TEMP){
            System.out.println("Turn down the thermostat");
            System.out.println("Wait for 5 minutes");
            System.out.println("Check the temperature again.");

            //prompting user again for temperature
            System.out.print("Enter temperature again: ");
            temperature = keyboard.nextDouble();
        }

        //reminding technician to check again
        System.out.println("Temperature is acceptable.");
        System.out.println("Check it again in 15 minutes");
    }
}
