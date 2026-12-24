/*11. Celsius to Fahrenheit Table
Write a program that displays a table of the Celsius
temperatures 0 through 20 and their Fahrenheit equivalents.
The formula for converting a temperature from Celsius to
Fahrenheit is F = 9/5 C + 32
where F is the Fahrenheit temperature and C is the Celsius
temperature. Your program must use a loop to display the table.
*/
package Repetition_Structures.Exercises;

public class CelsiusToFahrenheit {
    public static void main(String[] args){

        //displaying from celsius to fahrenheit
        System.out.println("Celsius \t Fahrenheit");
        System.out.println("_____________________");
        for (int celsius = 0; celsius <= 20; celsius++){
            double fahrenheit = (9.0
                    / 5.0) * celsius + 32;
            System.out.println(celsius + "\t\t\t\t" + fahrenheit);
        }
    }
}
