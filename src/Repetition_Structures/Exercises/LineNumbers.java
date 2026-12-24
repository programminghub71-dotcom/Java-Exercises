/*14. Line Numbers
Write a program that asks the user for the name of a file.
The program should display the contents of the file with
each line preceded with a line number followed by a colon.
The line numbering should start at 1
*/
package Repetition_Structures.Exercises;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class LineNumbers {
    public static void main(String[] args) throws IOException {
        //scanner keyboard input
        Scanner keyboard = new Scanner(System.in);

        //asking for file name
        System.out.print("Enter the name of the file: ");
        String fileName = keyboard.nextLine();

        //opening file
        File file = new File(fileName);
        Scanner inputFile = new Scanner(file);

        //initialize a variable
        int lineNumber = 1;

        //loop condition
        while (inputFile.hasNextLine()){
            //reading line
            String line = inputFile.nextLine();

            //displaying line
            System.out.println(lineNumber + ": " + line);

            //number increment
            lineNumber++;
        }
    }
}
