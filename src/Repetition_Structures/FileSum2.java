package Repetition_Structures;
import java.io.*;
import java.util.Scanner;

/**This program confirms the existence of the
 *file Numbers.txt before opening it.*/
public class FileSum2 {
    public static void main(String[] args) throws IOException{
        //accumulator
        double sum = 0.0;

        //making sure the file exist
        File file = new File("Numbers.txt");
        if (!file.exists()){
            System.out.println("The file Numbers.txt is not found.");
            System.exit(0);
        }

        //opening file for reading
        Scanner inputFile = new Scanner(file);

        //reading all values from the file
        while (inputFile.hasNext()){
            //reading value from the file
            double number = inputFile.nextDouble();

            //adding number to sum
            sum += number;
        }

        //closing file
        inputFile.close();

        //displaying sum of numbers
        System.out.println("The sum of the numbers in " +
                "Numbers.txt is " + sum);
    }
}
