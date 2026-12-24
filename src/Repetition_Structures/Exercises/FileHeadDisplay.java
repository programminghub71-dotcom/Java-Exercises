/*13. File Head Display
Write a program that asks the user for the name of a file.
The program should display only the first five lines of the
file’s contents. If the file contains fewer than five lines,
it should display the file’s entire contents.
*/
package Repetition_Structures.Exercises;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileHeadDisplay{
    public static void main(String[] args) throws IOException {
        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //getting the name of the file
        System.out.print("Enter the filename: ");
        String filename = keyboard.nextLine();

        //open file
        File file = new File(filename);
        Scanner inputFile = new Scanner(file);

        //initialize a counter
        int count = 0;

        //iterate over the content
        while (inputFile.hasNextLine() && count < 5){
            String line = inputFile.nextLine();

            System.out.println(line);
            count++;
        }
    }
}
