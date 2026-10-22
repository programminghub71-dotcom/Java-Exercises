/**This program opens a file containing the sales
 *amounts for a 30 days. it calculates and displays
 *the total sales and average daily sales.*/

package Methods;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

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

    /**The getFileName method prompts the user to enter
     *the name of the file to open.
     *@return A reference to a String object containing
     *the name of the file*/
    public static String getFileName(){
        //prompting user for the name of the file
        String file = JOptionPane.showInputDialog(
                "Enter the name of the file\n" +
                "containing 30 days of sales amount."
        );

        //return the file name
        return file;
    }

    /**The getTotalSales method opens a file,
     *reads the daily sales amounts, accumulating
     *the total. The total is returned.
     *@param filename the name of the file to open.
     *@return The total of the sales amount*/
    public static double getTotalSales(String filename) throws IOException{
        double total = 0.0; //accumulator
        double sales; //daily sales amount

        //open the file
        File file = new File(filename);
        Scanner inputFile = new Scanner(file);

        //loop condition for reading line from the
        //file, until the end of the file is encountered.
        while (inputFile.hasNext()){
            //reads daily sales amount
            sales = inputFile.nextDouble();

            //add sales to the accumulator
            total += sales;
        }

        //close file
        inputFile.close();

        return total; //returning total sales
    }

    /**The displayResults method display the total
     *and the average daily sales.
     *@param total The total sales.
     *@param avg The average sales.*/
    public static void displayResults(double total, double avg){
        //display the formatted total and average sales
        JOptionPane.showMessageDialog(null,
                String.format("The total sales for the period is $%,.2f\n" +
                                "The average daily sales were $%,.2f",
                        total, avg));
    }
}
