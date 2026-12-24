package Repetition_Structures;
import java.io.*;
import java.util.Scanner;

/**This program writes data to a file. It makes sure
 *the specified file does not exist before opening it.*/
public class FileWriteDemo2 {
    public static void main(String[] args) throws IOException{
        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //getting number of friends
        System.out.print("How many friends do you have? ");
        int numFriends = keyboard.nextInt();

        //remaining line consumption
        keyboard.nextLine();

        //getting filename
        System.out.print("Enter the filename: ");
        String fileName = keyboard.nextLine();

        //making sure the file does not exist
        File file = new File(fileName);
        if (file.exists()){
            System.out.println("The file " + fileName +
                    " already exists.");
            System.exit(0);
        }

        //opening file
        PrintWriter outputFile = new PrintWriter(file);

        //getting data and writing it to the file
        for (int i = 1; i <= numFriends; i++){
            //getting name of friend
            System.out.print("Enter the name of friend " +
                    "number " + i + ": ");
            String friendName = keyboard.nextLine();

            //writing name to file
            outputFile.println(friendName);
        }

        //closing file
        outputFile.close();
        System.out.println("Data written to the file.");
    }
}
