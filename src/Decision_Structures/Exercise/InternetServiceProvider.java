/*13. Internet Service Provider
An Internet service provider has three different
subscription packages for its customers:

Package A:  For $9.95 per month 10 hours of access are provided.
Additional hours are $2.00 per hour.
Package B:  For $13.95 per month 20 hours of access are provided.
Additional hours are $1.00 per hour.
Package C:  For $19.95 per month unlimited access is provided.

Write a program that calculates a customer’s monthly bill.
It should ask the user to enter the letter of the package
the customer has purchased (A, B, or C) and the number of hours
that were used. It should then display the total charges.
*/

package Decision_Structures.Exercise;

import java.util.Scanner;

public class InternetServiceProvider {
    public static void main(String[] args){

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the monthly bill for " +
                "the following packages ('A', 'B' or 'C'): ");
        String packages = keyboard.nextLine().toUpperCase();

        System.out.print("Enter the number of hours " +
                "used on the packages: ");
        short hours = keyboard.nextShort();

        if (packages.equals("A")){
            double total = 9.95;
            if (hours > 10)
                total += (hours - 10) * 2;
            System.out.printf("Total monthly bill charges: " +
                    "%.2f", total);
        }
        else if (packages.equals("B")){
            double total = 13.95;
            if (hours > 20)
                total += (hours - 20) * 1;
            System.out.printf("Total monthly bill charges: " +
                    "%.2f", total);
        }
        else if (packages.equals("C")){
            double total = 19.95;
            System.out.printf("Total monthly bill charges: " +
                    "%.2f", total);
        }
        else{
            System.out.println("Invalid package");
        }
    }
}
