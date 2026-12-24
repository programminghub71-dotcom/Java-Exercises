/*18. Word Game
Write a program that plays a word game with the user.
The program should ask the user to enter the following:
• His or her name
• His or her age
• The name of a city
• The name of a college
• A profession
• A type of animal
• A pet’s name
After the user has entered these items,
the program should display the following story,
inserting the user’s input into the appropriate locations:

There once was a person named NAME who lived in CITY.
At the age of AGE,NAME went to college at COLLEGE.
NAME graduated and went to work as a PROFESSION.
Then, NAME adopted a(n) ANIMAL named PETNAME.
They both lived happily ever after!
*/
package Java_Fundamentals.Exercises;

import java.util.Scanner;

public class WordGame {
    public static void main(String[] args){
        String name,city, college,
                profession, typeOfAnimal, petName;
        int age;

        Scanner ask = new Scanner(System.in);

        System.out.print("Enter your name: ");
        name = ask.nextLine();

        System.out.print("Enter your age: ");
        age = ask.nextInt();
        ask.nextLine();

        System.out.print("Enter the name of your city: ");
        city = ask.nextLine();

        System.out.print("Enter the name of your college: ");
        college = ask.nextLine();

        System.out.print("What's your profession: ");
        profession = ask.nextLine();

        System.out.print("Enter the type of your animal: ");
        typeOfAnimal = ask.nextLine();

        System.out.print("Enter your pet name: ");
        petName = ask.nextLine();

        System.out.println("There once was a person named " +
                name + " who lived in " + city +
                ". At the age of " + age + "," +
                name + " went to college at " +
                college + "." + name +
                " graduated and went to work as a "+
                profession + "." + " Then, " + name +
                " adopted a(n) " + typeOfAnimal +
                " named " + petName +
                ". They both lived happily ever after!");
    }
}
