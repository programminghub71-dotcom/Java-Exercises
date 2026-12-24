/*5. Sales Prediction
The East Coast sales division of a company generates
62 percent of total sales. Based on that percentage,
write a program that will predict how much
the East Coast division will generate
if the company has $4.6 million in sales this year.
Hint: Use the value 0.62 to represent 62 percent.*/
package Java_Fundamentals.Exercises;

public class SalesPrediction {
    public static void main(String[] args){
        final double TOTAL_SALES_PERCENTAGE = 0.62;
        double totalSales = 4600000;
        double salesGeneration;

        salesGeneration = totalSales * TOTAL_SALES_PERCENTAGE;
        System.out.println("The East Coast division will " +
                "generate $" + salesGeneration + " this year.");

    }
}
