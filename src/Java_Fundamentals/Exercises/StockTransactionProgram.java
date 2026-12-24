/*19. Stock Transaction Program
Last month Joe purchased some stock in Acme Software, Inc.
Here are the details of the purchase:
• The number of shares that Joe purchased was 1,000.
• When Joe purchased the stock, he paid $32.87 per share.
• Joe paid his stockbroker a commission that amounted
to 2% of the amount he paid for the stock.

Two weeks later Joe sold the stock.
Here are the details of the sale:
• The number of shares that Joe sold was 1,000.
• He sold the stock for $33.92 per share.
• He paid his stockbroker another commission
that amounted to 2% of the amount he received for the stock.

Write a program that displays the following information:
• The amount of money Joe paid for the stock.
• The amount of commission Joe paid his broker
when he bought the stock.
• The amount that Joe sold the stock for.
• The amount of commission Joe paid his broker
when he sold the stock.
• Display the amount of profit that Joe made
after selling his stock and paying the two
commissions to his broker.
(If the amount of profit that your program displays is a
negative number, then Joe lost money on the transaction.)
*/
package Java_Fundamentals.Exercises;

public class StockTransactionProgram {
    public static void main(String[] args){
        final int numberOfSharesBought =  1000;
        final double stockPerShareBought = 32.87;
        final double commissionPaid = 0.02;

        final int numberOfSharesSold = 1000;
        final double stockPerShareSold = 33.92;

        //buying the stock
        double amountOfMoneyPaidForStock =
                numberOfSharesBought *  stockPerShareBought;

        //broker commission when buying
        double amountOfCommissionPaidToBrokerForStockBought =
                amountOfMoneyPaidForStock * commissionPaid;

        //selling the stock
        double amountOfStockSold = numberOfSharesSold *
                stockPerShareSold;

        //broker commission when selling
        double amountOfCommissionPaidToBrokerForStockSold =
                amountOfStockSold * commissionPaid;

        //final profit
        double profit = amountOfStockSold -
                amountOfMoneyPaidForStock -
                amountOfCommissionPaidToBrokerForStockBought
                - amountOfCommissionPaidToBrokerForStockSold;

        System.out.printf("Amount of money paid for stock: " +
                "$%.2f%n", amountOfMoneyPaidForStock);
        System.out.printf("Broker commission for stock bought: " +
                "$%.2f%n", amountOfCommissionPaidToBrokerForStockBought);
        System.out.printf("Amount of money for stock sold: " +
                "$%.2f%n", amountOfStockSold);
        System.out.printf("Broker commission for stock sold: " +
                "$%.2f%n", amountOfCommissionPaidToBrokerForStockSold);
        System.out.printf("Profit: $%.2f%n", profit);

    }
}
