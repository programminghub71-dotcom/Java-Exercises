/*16. Present Value
Suppose you want to deposit a certain amount of money into
a savings account, and then leave it alone to draw interest
for the next 10 years. At the end of 10 years, you would like
to have $10,000 in the account. How much do you need to deposit
today to make that happen? You can use the following formula,
which is known as the present value formula,to find out:
P = F / (1 + r)n
The terms in the formula are as follows:
P is the present value, or the amount that
you need to deposit today.
F is the future value that you want in the account.
(In this case, F is $10,000.)
r is the annual interest rate.
n is the number of years that you plan to let the money
sit in the account.
Write a method named presentValue that performs this calculation.
The method should accept the future value, annual interest rate,
and number of years as arguments. It should return the present
value, which is the amount that you need to deposit today.
Demonstrate the method in a program that lets the user
experiment with different values for the formula’s terms.
*/
package Methods.Exercise;

import java.util.Scanner;

public class PresentValue {
    public static void main(String[] args){
        //getting the scanner class object for user input
        Scanner keyboard = new Scanner(System.in);

        //asking for future value, interest rate
        //and number of years
        System.out.print("How much money do you want in the " +
                "account in the future?");
        double futureValue = keyboard.nextDouble();

        System.out.print("Enter the annual interest rate " +
                "(e.g., 0.12 for 12%): ");
        double annualInterestRate = keyboard.nextDouble();

        System.out.print("Enter the number of years " +
                "you plan to make the money sit in the" +
                " account: ");
        int numberOfYears = keyboard.nextInt();

        double savingsAmountNeeded = presentValue(futureValue,
                annualInterestRate, numberOfYears);
        System.out.printf("The present value is $%,.2f",
                savingsAmountNeeded);
    }

    /**The presentValue method future value,
     *annual interest rate and number of years as
     *argument and return the present value needed
     *to deposit in a savings account.
     * formula: P = F / (1 + r)n
     *@param futureValue future value in account
     *@param annualInterestRate interest rate per year
     *@param numberOfYears time to for money to compound
     *@return present value*/
    public static double presentValue(double futureValue,
                                      double annualInterestRate,
                                      int numberOfYears){
        return futureValue /
                Math.pow((1 + annualInterestRate), numberOfYears);
    }
}
