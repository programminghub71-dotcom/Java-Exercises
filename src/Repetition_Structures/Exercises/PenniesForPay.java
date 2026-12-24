/*4. Pennies for Pay
Write a program that calculates the amount a person
would earn over a period of time if his or her salary is
one penny the first day, two pennies the second day, and
continues to double each day.
The program should display a table showing the salary
for each day, and then show the total pay at the end of
the period. The output should be displayed in a dollar
amount, not the number of pennies.
Input Validation: Do not accept a number less than 1 for
the number of days worked.
*/
package Repetition_Structures.Exercises;

import java.util.Scanner;

/**This program calculates the salary payment*/
public class PenniesForPay {
    public static void main(String[] args){
        //scanner keyboard object for input
        Scanner keyboard = new Scanner(System.in);

        //asking for number of days worked
        System.out.print("Enter the number of days worked: ");
        int numberOfDays = keyboard.nextInt();

        //getting starting salary variable in
        //pennies and convert to dollars
        double pay = 0.01;

        //set the total pay to zero
        double totalPay = 0.0;

        //input validation
        while (numberOfDays < 1){
            //asking for number of days worked
            System.out.print("Days worked must be at least " +
                    "1. Enter again: ");
            numberOfDays = keyboard.nextInt();
        }

        //Table heading
        System.out.println("\nDays\tSalary");
        System.out.println("---------------");
        //loop through number of days worked
        for (int day = 1; day <= numberOfDays; day++){
            //salary display for each day
            System.out.printf("%d\t\t$%.2f%n", day, pay);
            //adding total pay to pay
            totalPay += pay;
            //doubling pay
            pay *= 2; //doubling it each day
        }

        System.out.println("---------------------");
        System.out.printf("Total Pay: $%.2f%n", totalPay);
    }
}
