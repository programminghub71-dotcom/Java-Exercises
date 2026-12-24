/*13. Restaurant Bill
Write a program that computes the tax and tip on a restaurant bill.
The program should ask the user to enter the charge for the meal.
The tax should be 6.75 percent of the meal charge.
The tip should be 20 percent of the total after adding the tax.
Display the meal charge, tax amount, tip amount,
and total bill on the screen.
*/
package Java_Fundamentals.Exercises;

import java.util.Scanner;

public class RestaurantBill {
    public static void main(String[] args){
        double mealPrice, tip, tax, total;
        final double TAX_PERCENT = 0.0675;
        final double TIP_PERCENT = 0.2;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the charge of the meal: ");
        mealPrice = input.nextDouble();

        tax = mealPrice * TAX_PERCENT;
        tip = (mealPrice + tax) * TIP_PERCENT;
        total = mealPrice + tax + tip;

        // $%.2f%n = 2 decimal place
        // number like (2.00) and
        // %n = decimal number on newline
        System.out.printf("Meal charge: $%.2f%n", mealPrice);
        System.out.printf("Tax amount: $%.2f%n", tax);
        System.out.printf("Tip amount: $%.2f%n", tip);
        System.out.printf("Total amount: $%.2f%n", total);


    }
}
