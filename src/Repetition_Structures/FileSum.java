package Repetition_Structures;
import java.io.*;
import java.util.Scanner;

/**This program reads a series of numbers from a file
 * and accumulates their sum.*/
public class FileSum {
    public static void main(String[] args) throws IOException{

        //accumulator, initialized to 0.
        double sum = 0.0;

        //opening file for reading
        File file = new File("Numbers.txt");
        Scanner inputFile = new Scanner(file);

        //reading all values from the file
        //and calculating their total.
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
