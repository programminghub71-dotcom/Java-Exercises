/**This program opens a file containing the sales
 *amounts for a 30 days. it calculates and displays
 *the total sales and average daily sales.*/

package Methods;

import java.io.IOException;

public class SalesReport {
    public static void main(String[] args) throws IOException {
        final int NUM_DAYS = 30; //number of days of sales
        String fileName; //name of the file to open
        double totalSales; //total sales for period
        double averageSales; //average daily sales.

        //get name of the file
        fileName = getFileName();

        //get the total sales of the file
        totalSales = getTotalSales(fileName);

        //calculate average
        averageSales = totalSales / NUM_DAYS;

        //display total and average.
        displayResults(totalSales, averageSales);
        System.exit(0);
    }
}
