/*3. Rectangle Area—Complete the Program
If you have downloaded the book’s source code
from www.pearsonhighered.com/gaddis, you will find a partially
written program named AreaRectangle.java in this chapter’s
source code folder. Your job is to complete the program.
When it is complete, the program will ask the user to enter
the width and length of a rectangle, and then display the rectan-
gle’s area. The program calls the following methods,
which have not been written:
• getLength—This method should ask the user to enter the
rectangle’s length, and then return that value as a double.

• getWidth—This method should ask the user to enter the
rectangle’s width, and then return that value as a double.

• getArea—This method should accept the rectangle’s length
and width as arguments, and return the rectangle’s area.
The area is calculated by multiplying the length by the width.

• displayData—This method should accept the rectangle’s length,
width, and area as arguments, and
display them in an appropriate message on the screen.
*/
package Methods.Exercise;

import java.util.Scanner;

public class RectangleArea {
    //declaring the scanner class to be shared
    //and used by the other method
    private static Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args){
        //asking for length
        double length = getLength();

        //asking for width
        double width = getWidth();

        //calculating area
        double area = getArea(length, width);

        //displaying results
        displayData(length, width, area);
    }

    /**The getLength method ask the user for the
     *rectangle length and return it value*/
    public static double getLength(){
        //scanner object class for reading input
        Scanner keyboard = new Scanner(System.in);

        //asking for the length
        System.out.print("Enter the length of the rectangle: ");
        double length = keyboard.nextDouble();

        //returning length value
        return length;
    }

    /**The getWidth method ask the user for the
     *rectangle width and return it value*/
    public static double getWidth(){
        //scanner object class for reading input
        Scanner keyboard = new Scanner(System.in);

        //asking for the length
        System.out.print("Enter the width of the rectangle: ");
        double width = keyboard.nextDouble();

        //returning length value
        return width;
    }

    /**The getArea method accepts rectangle length and width
     *as arguments return it area.
     *@param length The length of the rectangle.
     *@param width The width of the rectangle.
     *@return return the area by multiplying the length
     *and the width.*/
    public static double getArea(double length, double width){
        //calculating the area
        return length * width;
    }

    /**The displayData method accept the rectangle length,
     *width and area as arguments and display them in
     * appropriate message on the screen.
     *@param length The rectangle length.
     *@param width The rectangle width.
     *@param area The rectangle area.*/
    public static void displayData(double length, double width,
                                   double area){
        System.out.printf("Length: %.2f%n", length);
        System.out.printf("Width: %.2f%n", width);
        System.out.printf("Area: %.2f%n", area);

    }
}
