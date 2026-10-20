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
}
