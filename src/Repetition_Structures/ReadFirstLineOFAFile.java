package Repetition_Structures;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**This program reads the first line from a file.*/
public class ReadFirstLineOFAFile {
    public static void main(String[] args) throws IOException{
        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //getting file name
        System.out.print("Enter the name of a file: ");
        String fileName = keyboard.nextLine();

        //opening file
        File file = new File(fileName);
        Scanner inputFile = new Scanner(file);

        //reading first line of the file
        String line = inputFile.nextLine();

        //displaying line
        System.out.println("The first line in the file is:");
        System.out.println(line);

        //closing file
        inputFile.close();
    }
}
