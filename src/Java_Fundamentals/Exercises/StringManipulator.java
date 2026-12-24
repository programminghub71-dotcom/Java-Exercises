/*12. String Manipulator
Write a program that asks the user to enter
the name of his or her favorite city.
Use a String variable to store the input.
The program should display the following:
• The number of characters in the city name
• The name of the city in all uppercase letters
• The name of the city in all lowercase letters
• The first character in the name of the city
*/
package Java_Fundamentals.Exercises;

import java.util.Scanner;

public class StringManipulator {
    public static void main(String[] args){
        String city;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter your favorite city name: ");
        city = input.nextLine();

        System.out.println("The number of characters " +
                "in the city name is: " + city.length());
        System.out.println("City name in uppercase: "
                 + city.toUpperCase());
        System.out.println("City name in lowercase: " +
                city.toLowerCase());
        System.out.println("City first name character: " +
                city.charAt(0));
    }
}
