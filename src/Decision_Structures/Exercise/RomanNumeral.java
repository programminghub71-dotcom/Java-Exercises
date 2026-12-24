/*1. Roman Numerals
Write a program that prompts the user to enter a number
within the range of 1 through 10.
The program should display the Roman numeral
version of that number. If the number is
outside the range of 1 through 10,
the program should display an error message.
*/
package Decision_Structures.Exercise;

import java.util.Scanner;

public class RomanNumeral {
    public static void main(String[] args){
        int number;

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a number in the range of " +
                "1 through 10: ");
        number = keyboard.nextInt();

        switch (number){
            case 1:
                System.out.println(number + " = I");
                break;
            case 2:
                System.out.println(number + " = II");
                break;
            case 3:
                System.out.println(number + " = III");
                break;
            case 4:
                System.out.println(number + " = IV");
                break;
            case 5:
                System.out.println(number + " = V");
                break;
            case 6:
                System.out.println(number + " = VI");
                break;
            case 7:
                System.out.println(number + " = VII");
                break;
            case 8:
                System.out.println(number + " = VIII");
                break;
            case 9:
                System.out.println(number + " = IX");
                break;
            case 10:
                System.out.println(number + " = X");
                break;
            default:
                System.out.println("Error: Please enter a " +
                        "number between 1 and 10.");
        }
    }
}
