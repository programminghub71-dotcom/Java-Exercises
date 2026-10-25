/*2. Retail Price Calculator
Write a program that asks the user to enter an item’s
wholesale cost and its markup percentage.
It should then display the item’s retail price.
For example:
• If an item’s wholesale cost is 5.00 and
its markup percentage is 100 percent, then the
item’s retail price is 10.00.

• If an item’s wholesale cost is 5.00 and
its markup percentage is 50 percent, then the
item’s retail price is 7.50.

The program should have a method named
calculateRetail that receives the wholesale cost and
the markup percentage as arguments, and returns the
retail price of the item.
*/

package Methods.Exercise;

import java.util.Scanner;

public class RetailPriceCalculator {
    public static void main(String[] args){
        //creating a scanner object for user input
        Scanner keyboard = new Scanner(System.in);

        //asking for wholesale cost
        System.out.print("Enter the wholesale cost for the item: ");
        double wholeSaleCost = keyboard.nextDouble();

        //asking for markUp percentage
        System.out.print("Enter the markup percentage: ");
        double markUpPercentage = keyboard.nextDouble();

        //calling retail price calculator program
        double retailPrice = calculateRetail(wholeSaleCost, markUpPercentage);
        System.out.printf("Retail Price: %.2f", retailPrice);
    }

    /**The calculateRetail method receives the wholesale cost
     *and the markup percentage and returning retail price.
     *@param wholesaleCost The wholesale cost of the item.
     *@param markUpPercentage The markup percentage of the item.
     *@return returning the retail price*/
    public static double calculateRetail(double wholesaleCost,
                                         double markUpPercentage){
        //calculating the retail price
        return wholesaleCost + (wholesaleCost * markUpPercentage / 100);
    }
}
