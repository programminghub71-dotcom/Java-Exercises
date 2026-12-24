package Repetition_Structures;
import java.io.*; //needed for file and IOException
import java.util.Scanner;

/**This program reads data from a file*/
public class FileReadDemo {
    public static void main(String[] args) throws IOException{
        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //getting file name
        System.out.print("Enter the filename: ");
        String fileName = keyboard.nextLine();

        //opening file
        File file = new File(fileName);
        Scanner inputFile = new Scanner(file);

        //reading lines from the file until no more are left
        while (inputFile.hasNext()){
            //read next name
            String friendName = inputFile.nextLine();

            //display last name read
            System.out.println(friendName);
        }

        //closing file
        inputFile.close();
    }
}
