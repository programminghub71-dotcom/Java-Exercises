package Repetition_Structures;

import javax.swing.*;

/**This program calculates a running*/
public class RunningTotalSales {
    public static void main(String[] args){
        int days; //number of days
        double sales; //daily sales figure
        double totalSales; //Accumulator
        String input; //user input

        //number of days input
        input = JOptionPane.showInputDialog("For how many " +
                "days do you have sales figures?");
        days = Integer.parseInt(input);

        //setting accumulator to zero
        totalSales = 0.0;

        //sales figures and running total calculation
        for (int count = 1; count <= days; count++){
            input = JOptionPane.showInputDialog("Enter the " +
                    "sales for day " + count + ": ");

            sales = Double.parseDouble(input);

            totalSales += sales; // total sales added sales
        }

        //result
        JOptionPane.showMessageDialog(null,
                String.format("The total sales are $%,.2f",
                        totalSales));

        System.exit(0);
    }
}
