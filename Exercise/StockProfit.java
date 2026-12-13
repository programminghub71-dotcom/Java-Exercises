/*10. Stock Profit
The profit from the sale of a stock can be calculated as follows:
Profit = ((NS * SP) - SC) - ((NS * PP) + PC)
where NS is the number of shares, PP is the purchase price per share,
PC is the purchase commission paid, SP is the sale price per share,
and SC is the sale commission paid. If the calculation yields
a positive value, then the sale of the stock resulted in a profit.
If the calculation yields a negative number, then the sale resulted
in a loss.
Write a method that accepts as arguments the number of shares,
the purchase price per share, the purchase commission paid,
the sale price per share, and the sale commission paid.
The method should return the profit (or loss) from the sale of stock.
 Demonstrate the method in a program that asks the user to enter
 the necessary data and displays the amount of the profit or loss.
*/

package Methods.Exercise;

import java.util.Scanner;

public class StockProfit {
    private static final Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args){
        //calling methods
        //asking for number of shares
        int numberOfShares = getNumberOfShares();

        //asking for purchase price per share
        double purchasePricePerShare = getPurchasePricePerShare();

        //asking for commission paid on purchase
        double purchaseCommissionPaid = getPurchaseCommissionPaid();

        //asking for sale price per share
        double salePricePerShare = getSellingPricePerShare();

        //asking for sale commission paid
        double saleCommissionPaid = getSaleCommissionPaid();
    }

    /**Necessary data for asking shares*/
    public static int getNumberOfShares(){
        System.out.print("Enter the number of shares: ");
        return keyboard.nextInt();
    }

    /**Necessary data for purchase price per share.*/
    public static double getPurchasePricePerShare(){
        System.out.print("Enter the purchase price per share: ");
        return keyboard.nextDouble();
    }

    /**Necessary data for purchase commission paid*/
    public static double getPurchaseCommissionPaid(){
        System.out.print("Enter the purchase commission paid: ");
        return keyboard.nextDouble();
    }

    /**Necessary data for selling price per share*/
    public static double getSellingPricePerShare(){
        System.out.print("Enter the selling price per share: ");
        return keyboard.nextDouble();
    }

    /**Necessary data for sale commission paid.*/
    public static double getSaleCommissionPaid(){
        System.out.print("Enter the sale commission paid: ");
        return keyboard.nextDouble();
    }
}
