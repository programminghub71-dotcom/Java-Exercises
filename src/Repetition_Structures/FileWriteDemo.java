package Repetition_Structures;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**This program writes data to a file*/
public class FileWriteDemo {
    public static void main(String[] args) throws IOException{
        String fileName; //file name
        String friendName; //friend name
        int numFriends; // number of friends

        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //getting number of friends
        System.out.print("How many friends do you have? ");
        numFriends = keyboard.nextInt();

        //consume the remaining newline character
        keyboard.nextLine();

        //getting file name
        System.out.print("Enter the file name: ");
        fileName = keyboard.nextLine();

        //opening the file
        PrintWriter outputFile = new PrintWriter(fileName);

        //getting data and write it to the file
        for (int i = 1; i <= numFriends; i++){
            // name of a friend
            System.out.print("Enter the name of friend " +
                    "number " + i + ": ");
            friendName = keyboard.nextLine();

            //writing friend name to the file
            outputFile.println(friendName);
        }

        //closing file
        outputFile.close();
        System.out.println("Data written to the file.");
    }
}
