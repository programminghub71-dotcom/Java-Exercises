package Repetition_Structures;

import java.util.Scanner;

/**This program displays a rectangular pattern
 *of asterisks(*) using nested loop.*/
public class RectangularPatternNestedLoop {
    public static void main(String[] args){
        //rows and columns of the asterisks
        int rows, cols;

        //scanner object for keyboard input
        Scanner keyboard = new Scanner(System.in);

        //getting number of rows and columns
        System.out.print("How many rows? ");
        rows = keyboard.nextInt();

        System.out.print("How many columns? ");
        cols = keyboard.nextInt();

        // loop condition
        for (int r = 0; r < rows; r++){
            for (int c = 0; c < cols; c++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
