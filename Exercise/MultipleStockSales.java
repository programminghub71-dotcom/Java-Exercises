/*11. Multiple Stock Sales
Use the method that you wrote for Programming Challenge 10
(Stock Profit) in a program that calculates the total profit
or loss from the sale of multiple stocks. The program should
ask the user for the number of stock sales, and
the necessary data for each stock sale. It
should accumulate the profit or loss for each stock sale
and then display the total.
*/
package Methods.Exercise;

import java.util.Scanner;

public class MultipleStockSales {
    public static void main(String[] args){
        //calling methods
        int numberOfStockSales = getNumberOfStockSales();

        //initializing total profit or loss
        double totalProfitOrLoss = 0;

        //iterating on number of stock sales
        for (int count = 1; count <= numberOfStockSales; count++){

            //collecting the five required stock inputs
            int numberOfShares = StockProfit.getNumberOfShares();
            double purchasePricePerShare = StockProfit.getPurchasePricePerShare();
            double purchaseCommissionPaid = StockProfit.getPurchaseCommissionPaid();
            double salePricePerShare = StockProfit.getSellingPricePerShare();
            double saleCommissionPaid = StockProfit.getSaleCommissionPaid();

            //profit calculation
            double individualProfitOrLoss =
                    StockProfit.calcStockProfit(numberOfShares,
                    purchasePricePerShare, purchaseCommissionPaid,
                    salePricePerShare, saleCommissionPaid);

            //add to the accumulator
            totalProfitOrLoss += individualProfitOrLoss;
        }

        //display results
        System.out.printf("The total profit or loss from " +
                "the multiple stock sales are %.2f%n", totalProfitOrLoss);
    }

    /**Necessary data for number of sales*/
    public static int getNumberOfStockSales(){
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Enter the number of stock sales: ");
        return keyboard.nextInt();
    }
}
