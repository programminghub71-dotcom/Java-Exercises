/*6. File Letter Counter
Write a program that asks the user to enter the name of a file,
and then asks the user to enter a character.
The program should count and display the number of times
that the specified character appears in the file.
Use Notepad or another text editor to create a simple
file that can be used to test the program.
*/
package Repetition_Structures.Exercises;
import java.io.*;
import java.util.Scanner;

public class FileLetterCounter {
    public static void main(String[] args) throws IOException{
        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //asking for filename
        System.out.print("Enter the name of a file: ");
        String filename = keyboard.nextLine();

        //asking for character
        System.out.print("Enter a character: ");
        String input = keyboard.nextLine();
        char character = input.charAt(0);

        //open the file
        File file = new File(filename);
        Scanner inputFile = new Scanner(file);

        //initialize counter
        int counter = 0;

        //loop through file
        while (inputFile.hasNextLine()){
            String line = inputFile.nextLine();

            for (int count = 0; count < line.length(); count++)
                if (line.charAt(count) == character)
                    counter++;
        }

        System.out.println("The character '" + character +
                "' appears " + counter + " times in the file.");
        inputFile.close();
    }
}
