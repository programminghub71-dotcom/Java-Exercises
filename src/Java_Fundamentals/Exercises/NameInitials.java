/*2. Name and Initials
Write a program that has the following String variables:
firstName, middleName, and lastName.
Initialize these with your first, middle, and last names.

The program should also have the following char variables:
firstInitial, middleInitial, and lastInitial.
Store your first, middle, and last initials in these variables.
The program should display the contents of these variables
on the screen.*/
package Java_Fundamentals.Exercises;

public class NameInitials {
    public static void main(String[] args){

        String firstName, middleName ,lastName;
        firstName = "Leo";
        middleName = "Papa";
        lastName = "Tattrah";

        char firstInitial, middleInitial, lastInitial;
        firstInitial = firstName.charAt(0);
        middleInitial = middleName.charAt(0);
        lastInitial = lastName.charAt(0);

        System.out.println(firstName);
        System.out.println(middleName);
        System.out.println(lastName);

        System.out.println(firstInitial);
        System.out.println(middleInitial);
        System.out.println(lastInitial);
    }
}
