/*15. Uppercase File Converter
Write a program that asks the user for the names of two files.
The first file should be opened for reading and
the second file should be opened for writing.
The program should read the contents of the first file,
change all characters to uppercase, and store the results in the
second file.
The second file will be a copy of the first file,
except that all the characters will be uppercase.
Use Notepad or another text editor to create a simple file
that can be used to test the program.
*/

package Repetition_Structures.Exercises;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class UpperCaseFileConverter {
    public static void main(String[] args) throws IOException {
        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //asking for two files name
        System.out.print("Enter the name of file 1: ");
        String firstFile = keyboard.nextLine();

        System.out.print("Enter the name of file 2: ");
        String secondFile = keyboard.nextLine();

        //opening first file for reading
        File myFirstFile = new File(firstFile);
        Scanner inputFile = new Scanner(myFirstFile);

        //opening second file for writing
        PrintWriter outFile = new PrintWriter(secondFile);

        //reading content of first file
        while (inputFile.hasNextLine()){
            //getting actual content of
            //the first file line by line
            String line = inputFile.nextLine();

            //convert characters line to uppercase
            String upperCaseLine = line.toUpperCase();

            //writing and copying
            //first file to second file
            outFile.println(upperCaseLine);
        }

        //closing both files
        outFile.close();
        inputFile.close();
    }
}
