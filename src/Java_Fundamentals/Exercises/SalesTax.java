/*7. Sales Tax
Write a program that will ask the user to enter
the amount of a purchase.
The program should then compute the state and county sales tax.
Assume the state sales tax is 4 percent and the county sales tax
is 2 percent. The program should display the amount of the
purchase, the state sales tax, the county sales tax,
the total sales tax, and the total of the sale
(which is the sum of the amount of purchase plus
the total sales tax).
Hint: Use the value 0.02 to represent 2 percent,
and 0.04 to represent 4 percent.*/

package Java_Fundamentals.Exercises;

import java.util.Scanner;

public class SalesTax {
    public static void main(String[] args){
        double purchase;
        final double STATE_SALES_TAX_RATE, COUNTY_SALES_TAX_RATE;
        STATE_SALES_TAX_RATE = 0.04;
        COUNTY_SALES_TAX_RATE = 0.02;

        Scanner ask = new Scanner(System.in);
        System.out.print("Enter purchase amount: ");
        purchase = ask.nextDouble();

        double countySalesTax = COUNTY_SALES_TAX_RATE * purchase;
        double stateSalesTax = STATE_SALES_TAX_RATE * purchase;
        double totalSalesTax = countySalesTax + stateSalesTax;
        double totalSales = purchase + totalSalesTax;

        System.out.println("Purchase: $" + purchase);
        System.out.println("State Sale Tax: $" + stateSalesTax);
        System.out.println("County Sale Tax: $" + countySalesTax);
        System.out.println("Total Sale Tax: $" + totalSalesTax);
        System.out.println("Total Sales: $" + totalSales);

    }
}
