/*12. Bar Chart
Write a program that asks the user to enter today’s
sales for five stores. The program should display a
bar chart comparing each store’s sales.
Create each bar in the bar chart by displaying a row of
asterisks. Each asterisk should represent $100 of sales.
Here is an example of the program’s output:
Enter today's sales for store 1: 1000 [Enter]
Enter today's sales for store 2: 1200 [Enter]
Enter today's sales for store 3: 1800 [Enter]
Enter today's sales for store 4: 800 [Enter]
Enter today's sales for store 5: 1900 [Enter]
SALES BAR CHART
Store 1: **********
Store 2: ************
Store 3: ******************
Store 4: ********
Store 5: *******************
*/
package Repetition_Structures.Exercises;

import java.util.Scanner;

public class BarChart {
    public static void main(String[] args){
        int storeSales; // store variable

        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //outer loop for asking the user
        // for today's sales for five stores repeatedly
        System.out.println("SALES BAR CHART");
        for (int count = 1; count <= 5; count++){
            System.out.print("Enter today's sales for store "
                    + count + ": ");
            storeSales = keyboard.nextInt();

            //number of asterisks
            int numberOfAsterisks = storeSales / 100;

            System.out.print("Store " + count + ": ");

            //inner loop for displaying asterisks
            //(*) number of times for each store
            for (int value = 1; value <= numberOfAsterisks;
                 value++)
                System.out.print("*");

            System.out.println();
        }

    }
}
