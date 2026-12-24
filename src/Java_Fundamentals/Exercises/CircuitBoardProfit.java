/*11. Circuit Board Profit
An electronics company sells circuit boards
at a 40 percent profit. If you know the retail
price of a circuit board,
you can calculate its profit with the following formula:
Profit = Retail price × 0.4
Write a program that asks the user for the
retail price of a circuit board, calculates the
amount of profit earned for that product,
and displays the results on the screen.
*/
package Java_Fundamentals.Exercises;

import java.util.Scanner;

public class CircuitBoardProfit {
    public static void main(String[] args){
        final double PROFIT_PERCENT = 0.4;
        double retailPrice, profit;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the circuit board" +
                " retail price: ");
        retailPrice = input.nextDouble();

        profit = retailPrice * PROFIT_PERCENT;

        System.out.printf("Profit amount earned on " +
                "circuit board is: $%.2f", profit);
    }
}
