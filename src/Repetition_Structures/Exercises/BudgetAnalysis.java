/*16. Budget Analysis
Write a program that asks the user to enter the amount
that he or she has budgeted for a month.
A loop should then prompt the user to enter each of
his or her expenses for the month, and keep a running total.
When the loop finishes, the program should display the
amount that the user is over or under budget.
*/
package Repetition_Structures.Exercises;

import java.util.Scanner;

public class BudgetAnalysis {
    public static void main(String[] args){
        //scanner input object
        Scanner keyboard = new Scanner(System.in);

        //asking for monthly amount budget
        System.out.print("Enter your monthly amount budget: ");
        int monthlyAmountBudget = keyboard.nextInt();

        //asking for expenses
        System.out.print("Enter your expenses for the month: ");
        int expenses = keyboard.nextInt();

        //initializing a running total (accumulator)
        int runningTotal = 0;

        //sentinel-controlled loop for asking for expenses
        while (expenses != -1){
            //adding expenses to the running total
            runningTotal += expenses;

            //asking for another expenses to quit the loop
            System.out.print("Enter your expenses or (-1 to end): ");
            expenses = keyboard.nextInt();
        }

        //calculating for the over or under budget
        double remainingBudgetAmount =
                monthlyAmountBudget - runningTotal;

        //results
        String overallBudget =
                remainingBudgetAmount > 0 ?
                "Your amount " + remainingBudgetAmount +
                        " is under budget." : "Your amount "
                        + remainingBudgetAmount + " is over budget.";

        System.out.println(overallBudget);
    }
}
