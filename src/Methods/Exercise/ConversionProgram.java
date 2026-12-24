/*8. Conversion Program
Write a program that asks the user to enter a distance in meters.
The program will then present the following menu of selections:
1. Convert to kilometers
2. Convert to inches
3. Convert to feet
4. Quit the program
The program will convert the distance to kilometers,
inches, or feet, depending on the user’s selection.
Here are the specific requirements:

• Write a void method named showKilometers, which accepts
the number of meters as an argument. The method should display
the argument converted to kilometers.
Convert the meters to kilometers using the following formula:
kilometers = meters * 0.001

• Write a void method named showInches, which accepts
the number of meters as an argument. The method should display
the argument converted to inches.
Convert the meters to inches using the following formula:
inches = meters * 39.37

• Write a void method named showFeet, which accepts
the number of meters as an argument. The method should display
the argument converted to feet.
Convert the meters to feet using the following formula:
feet = meters * 3.281

• Write a void method named menu that displays the
menu of selections. This method should not accept any arguments.

• The program should continue to display the menu
until the user enters 4 to quit the program.

• The program should not accept negative numbers
for the distance in meters.

• If the user selects an invalid choice from the menu,
the program should display an error message.

Here is an example session with the program,
using console input. The user’s input is shown in bold.
Enter a distance in meters: 500 [Enter]
1. Convert to kilometers
2. Convert to inches
3. Convert to feet
4. Quit the program

Enter your choice: 1 [Enter]
500 meters is 0.5 kilometers.
1. Convert to kilometers
2. Convert to inches
3. Convert to feet
4. Quit the programProgramming Challenges

Enter your choice: 3 [Enter]
500 meters is 1640.5 feet.
1. Convert to kilometers
2. Convert to inches
3. Convert to feet
4. Quit the program

Enter your choice: 4 [Enter]
Bye
*/
package Methods.Exercise;

import java.util.Scanner;

public class ConversionProgram {
    //declaring constants variables and the scanner class
    private static final Scanner keyboard = new Scanner(System.in);

    private static final double KILOMETERS_CONVERSION = 0.001;
    private static final double INCHES_CONVERSION = 39.37;
    private static final double FEET_CONVERSION = 3.281;


    public static void main(String[] args){
        //asking user for distance in meters
        double distanceInMeters = getDistanceInMeters();

        //initializing choice variable
        int choice = 0;

        //displaying menu as long as choice is not 4
        while (choice != 4){
            //menu options display
            menu();

            //asking choice input
            System.out.print("Enter your choice: ");
            choice = keyboard.nextInt();

            //displaying conversions depending on
            //menu selections
            switch (choice){
                case 1:
                    showKilometers(distanceInMeters);
                    break;

                case 2:
                    showInches(distanceInMeters);
                    break;

                case 3:
                    showFeet(distanceInMeters);
                    break;

                case 4:
                    System.out.println("Bye");
                    break;

                default:
                    System.out.println("Error! Invalid choice number");
            }
        }

    }

    /**The getDistanceInMeters ask input for distance in meters.
     *@return the value*/
    public static double getDistanceInMeters(){
        System.out.print("Enter a distance in meters: ");
        double distance = keyboard.nextDouble();

        //validating input
        while (distance < 0){
            System.out.print("Distance cannot be a negative " +
                    "number.\nEnter a distance in meters: ");
            distance = keyboard.nextDouble();
        }

        return distance;
    }

    /**The getUserMenuSelection method displays the selections of
     *menus entered by the user.*/
    private static void menu(){
        System.out.println(" 1. Convert to kilometers ");
        System.out.println(" 2. Convert to inches ");
        System.out.println(" 3. Convert to feet ");
        System.out.println(" 4. Quit the program ");

    }

    /**The showKilometers method accepts the number of
     *meters as argument and return argument converted
     *to kilometers.
     *@param meters number of meters
     *display converted meter to kilometer*/
    public static void showKilometers(double meters){
        double kilometers = meters * KILOMETERS_CONVERSION;
        System.out.println(meters + " meters is " + kilometers + " kilometers.");
    }

    /**The showInches method accepts the number of
     *meters as argument and return argument converted
     *to inches.
     *@param meters number of meters
     *display converted meter to inches.*/
    public static void showInches(double meters){
        double inches = meters * INCHES_CONVERSION;
        System.out.println(meters + " meters is " + inches + " inches.");
    }

    /**The showFeet method accepts the number of meters
     *as an argument.
     *@param meters number of meters.
     *display converted meters to feet.*/
    public static void showFeet(double meters){
        double feet = meters * FEET_CONVERSION;
        System.out.println(meters + " meters is " + feet + " feet.");
    }
}
