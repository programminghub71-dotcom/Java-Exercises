/*In the Spotlight:
Using Methods
Your friend Michael runs a catering company.
Some of the ingredients that his recipes require are measured
in cups. When he goes to the grocery store to buy those
ingredients, however, they are sold only by the fluid ounce.
He has asked you to write a simple program
that converts cups to fluid ounces.

You design the following algorithm:
1. Get the number of cups from the user.
2. Convert the number of cups to fluid ounces.
3. Display the result.

This algorithm lists the top level of tasks that
the program needs to perform, and becomes
the basis of the class’s main method.
The class will also have the following methods:
• getCups—This method will prompt the user to enter
the number of cups, and then return that value as a double.

• cupsToOunces—This method will accept the number of cups
as an argument and then return the equivalent number of fluid
ounces as a double.

• displayResults—This method displays a message indicating
the results of the conversion.
*/
package Methods;

import javax.swing.*;

public class CupConverter {
    public static void main(String[] args){
        double cups; //number of cups variable
        double ounces; //number of ounces variable

        //get number of cups
        cups = getCups();

        //convert the cups to fluid ounces
        ounces = cupsToOunces(cups);

        //display the results
        displayResults(cups, ounces);
        System.exit(0);
    }

    /**The getCups method prompts the user to enter
     *a number of cups.
     *@return The number of cups entered by the user.*/
    public static double getCups(){
        String input; // To hold input
        double numCups; //To hold cups

        //get number of cups from user
        input = JOptionPane.showInputDialog(
                "This program converts measurements\n" +
                "in cups to fluid ounces. For your\n" +
                "reference the formula is:\n" +
                "     1 cup = 8 fluid ounces\n\n" +
                "Enter the number of cups."
        );

        //convert input to a double
        numCups = Double.parseDouble(input);

        //return the number of cups
        return numCups;
    }

    /**The cupsToOunces method converts a number of cups
     *to fluid ounces, using the formula 1 cup = 8 fluid ounces.
     *@param numCups the number of cups to convert.
     *@return The number of ounces.*/
    public static double cupsToOunces(double numCups){
        return numCups * 8.0;
    }

    /**The displayResults method display a message showing
     *the results of the conversion.
     *@param cups a number of cups.
     *@param ounces a number of ounces*/
    public static void displayResults(double cups, double ounces){
        //display the number of ounces
        JOptionPane.showMessageDialog(null,
                cups + " cups equals " + ounces +
                " fluid ounces.");
    }
}
