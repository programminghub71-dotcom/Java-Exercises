/*15. Stock Commission
Kathryn bought 600 shares of stock at a price of $21.77 per share.
She must pay her stockbroker a 2 percent commission
for the transaction.
Write a program that calculates and displays the following:
• The amount paid for the stock alone (without the commission)
• The amount of the commission
• The total amount paid (for the stock plus the commission)
*/
package Java_Fundamentals.Exercises;

public class StockCommission {
    public static void main(String[] args){
        final double price_per_stock_per_share = 21.77;
        final double sharesOfStockBought = 600;
        final double commission = 0.02;
        double amountPaidForStockAlone,
                amountOfCommission, totalAmountPaid;

        amountPaidForStockAlone = price_per_stock_per_share *
                sharesOfStockBought;

        amountOfCommission = commission * amountPaidForStockAlone;

        totalAmountPaid = amountPaidForStockAlone + amountOfCommission;

        System.out.printf("Amount paid for stock alone: %.2f%n",
                amountPaidForStockAlone);
        System.out.printf("Amount of commission: %.2f%n",
                amountOfCommission);
        System.out.printf("Total amount paid: %.2f%n",
                totalAmountPaid);
    }
}
