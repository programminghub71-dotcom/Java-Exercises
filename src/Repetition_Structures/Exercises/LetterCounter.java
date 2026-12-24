/*5. Letter Counter
Write a program that asks the user to enter a string,
and then asks the user to enter a character.
The program should count and display the number of times
that the specified character appears in the string.
*/
package Repetition_Structures.Exercises;

import java.util.Scanner;

public class LetterCounter {
    public static void main(String[] args){
        //scanner keyboard object for input
        Scanner keyboard = new Scanner(System.in);

        //asking for string
        System.out.print("Enter a String: ");
        String string = keyboard.nextLine();

        //asking for character
        System.out.print("Enter a Character: ");
        String input = keyboard.nextLine();
        char character = input.charAt(0);

        //counter initialization
        int counter = 0;

        //looping through the string
        for (int count = 0; count < string.length(); count++){
            //checking for current character position
            //matching string
            if (string.charAt(count) == character)
                counter += 1;
        }

        //display the counting character
        //number of the string
        System.out.println("The character '" + character +
                "' appears " + counter + " times in the string '" +
                string + "'.");
    }
}
