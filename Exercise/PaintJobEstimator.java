/*4. Paint Job Estimator
A painting company has determined that for every 115 square
feet of wall space, one gallon of paint and eight hours of labor
will be required.
The company charges $18.00 per hour for labor.
Write a program that allows the user to enter
the number of rooms to be painted and the price of the paint
per gallon.
It should also ask for the square feet of wall space in
each room. The program should have methods that return the following data:
• The number of gallons of paint required
• The hours of labor required
• The cost of the paint
• The labor charges
• The total cost of the paint job
Then it should display the data on the screen.
*/
package Methods.Exercise;

import java.util.Scanner;

public class PaintJobEstimator {
    //declaring constant variables as private to be
    // used by methods and the scanner class
    private final static Scanner keyboard = new Scanner(System.in);

    private static final int SQUARE_FEET_OF_WALL_SPACE = 115;
    private static final int HOURS_OF_LABOUR = 8;
    private static final double CHARGES_PER_HOUR_OF_LABOUR = 18.00;
    private static final int A_GALLON_OF_PAINT = 1;

    public static void main(String[] args){
        //calling methods for user prompts
        int rooms = numberOfRooms();
        double paintPricePerGallon = priceOfPaintPerGallon();

        //total wall space calculations for multiple rooms
        double totalWallSpace = 0;
        for (int count = 1; count <= rooms; count++){
            double wallSpace = squareFeetOfWallSpace();
            totalWallSpace += wallSpace;
        }

        //number of gallons of paint required.
        double gallonsOfPaint = numberOfGallonsOfPaint(totalWallSpace);

        //hours of labour required
        double hoursOfLabour = getHoursOfLabour(totalWallSpace);

        //cost of paint
        double paintCost = getCostOfPaint(gallonsOfPaint, paintPricePerGallon);

        //charges per labour
        double chargesPerLabour = getLabourCharges(hoursOfLabour);

        //total cost of paint
        double totalCost = getTotalPaintCost(paintCost, chargesPerLabour);

        //Output display
        displayData(gallonsOfPaint, hoursOfLabour, paintCost,
                chargesPerLabour, totalCost);
    }

    /**User Input information about number of
     *rooms to be painted, price of paint per gallon
     *and square feet of wall space of each room*/
    public static int numberOfRooms(){
        System.out.print("Enter the number of rooms to be painted: ");
        return keyboard.nextInt();
    }

    public static double priceOfPaintPerGallon(){
        System.out.print("Enter the price of paint per gallon: ");
        return keyboard.nextDouble();
    }

    public static double squareFeetOfWallSpace(){
        System.out.print("Enter the square feet of " +
                "wall space in each room: ");
        return keyboard.nextDouble();
    }

    /**The numberOfGallonsOfPaint method takes
     *the total wall space of each room as argument
     *and returns the calculation of gallons of paint.
     * which it formulae is total wall space divided
     *by the square feet of the wall space.
     *@param totalWallSpace the total wall space of the room.
     *@return the value.*/
    public static double numberOfGallonsOfPaint(double totalWallSpace){
        return Math.ceil(totalWallSpace / SQUARE_FEET_OF_WALL_SPACE);
    }

    /**The getHoursOfLabour method accepts the total
     *wall space as an argument and calculate the
     *required hours of labor used in the job.
     *formulae: total wall space divided by
     *square feet of wall space times the hours of the labour
     *@param totalWallSpace the total wall space of the room.
     *@return the calculated hours.*/
    public static double getHoursOfLabour(double totalWallSpace){
        return (totalWallSpace / SQUARE_FEET_OF_WALL_SPACE)
                        * HOURS_OF_LABOUR;
    }

    /**The getCostOfPaint accepts the number of gallons
     *of paint and the price per gallon of paint.
     * formulae: gallon of paint times price per gallon
     *@param gallonOfPaint number of gallon of paint.
     *@param pricePerGallon price of paint per gallon.
     *@return the cost of paint.*/
    public static double getCostOfPaint(double gallonOfPaint,
                                        double pricePerGallon){
        return gallonOfPaint * pricePerGallon;
    }

    /**The getLabourCharges accept hours as an argument
     *and calculates the charges of each labour
     * formulae: hours times charges of labour per hour.
     *@param hours hours of labour
     *@return the hours calculated.*/
    public static double getLabourCharges(double hours){
        return hours * CHARGES_PER_HOUR_OF_LABOUR;
    }

    /**The getTotalPaintCost of the paint job calculates
     *the cost of the paint and charges of labour.
     * formulae: cost of paint plus charges of labour.
     *@param paintCost cost of paint.
     *@param labourCharges charges of labour.
     *@return the total cost.*/
    public static double getTotalPaintCost(double paintCost,
                                        double labourCharges){
        return paintCost + labourCharges;
    }

    /**The displayData method show the outputs of
     *the method and their calls.
     *@param gallons number of gallons.
     *@param hours hours of labour required.
     *@param paintCost cost of paint.
     *@param labourCharges charges per labour.
     *@param totalCost total cost of paint.*/
    public static void displayData(double gallons,
                                   double hours, double paintCost,
                                   double labourCharges,
                                   double totalCost){
        System.out.printf("Number of gallons of paint required: " +
                "%.2f%n", gallons);
        System.out.printf("Hours of labour required: " +
                "%.2f%n", hours);
        System.out.printf("Cost of paint: " +
                "%.2f%n", paintCost);
        System.out.printf("Charges of labour: " +
                "%.2f%n", labourCharges);
        System.out.printf("Total Paint Job Cost: " +
                "%.2f%n", totalCost);
    }
}