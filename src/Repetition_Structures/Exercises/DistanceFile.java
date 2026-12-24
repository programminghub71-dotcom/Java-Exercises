/*3. Distance File
Modify the program you wrote for Programming Challenge 2
(Distance Traveled) so it writes the report to a file
instead of the screen. Open the file in Notepad or
another text editor to confirm the output.
*/
package Repetition_Structures.Exercises;
import java.io.*;
import java.util.Scanner;

/**This program writes a distance traveled
 *data to a file*/
public class DistanceFile {
    public static void main(String[] args) throws IOException{
        //getting variable names
        int distance, speed, hours;

        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //speed and hours input
        System.out.print("Enter vehicle speed in " +
                "miles-per-hour: ");
        speed = keyboard.nextInt();

        System.out.print("Enter number of hours traveled: ");
        hours = keyboard.nextInt();

        //remaining newline consumption
        keyboard.nextLine();

        //getting file name
        System.out.print("Enter filename: ");
        String fileName = keyboard.nextLine();

        //opening file
        PrintWriter outputFile = new PrintWriter(fileName);

        //validate data of speed and write to file
        while (speed < 0){
            System.out.print("Speed cannot be negative. " +
                    "Enter vehicle speed in miles-per-hour " +
                    "again: ");
            speed = keyboard.nextInt();

            //write the name to file
            outputFile.println(speed);
        }

        //validate data of hours and write to file
        while (hours < 1){
            System.out.print("Hours must be at least 1. " +
                    "Enter the number of hours traveled: ");
            hours = keyboard.nextInt();

            //write the name to file
            outputFile.println(hours);
        }

        //loop through data and writes to the file
        outputFile.println("Hour \t Distance Traveled");
        outputFile.println("__________________________");
        for (int time = 1; time <= hours; time++){
            distance = speed * time;

            //write data to file
            outputFile.println(time + "\t\t" + distance);
        }

        //close the file
        outputFile.close();
        System.out.println("Data written to file.");
    }
}
