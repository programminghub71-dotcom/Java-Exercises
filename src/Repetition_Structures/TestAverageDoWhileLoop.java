package Repetition_Structures;

import java.util.Scanner;

/**This program demonstrate user controlled loop
 * (do-while loop)*/
public class TestAverageDoWhileLoop {
    public static void main(String[] args){
        int score1, score2, score3; //3 test scores
        double average; //average test score
        char repeat;  // to hold "yes for y" and "no for n"
        String input; // test input

        System.out.println("This program calculates the " +
                "average of three test scores.");


        // keyboard input
        Scanner keyboard = new Scanner(System.in);

        // do-while loop condition for many sets of
        // test scores the user wants
        do {
            //first test score
            System.out.print("Enter score #1: ");
            score1 = keyboard.nextInt();

            //second test score
            System.out.print("Enter score #2: ");
            score2 = keyboard.nextInt();

            //third test score
            System.out.print("Enter score #1: ");
            score3 = keyboard.nextInt();

            //remaining line
            keyboard.nextLine();

            //average test scores calculation
            average = (score1 + score2 + score3) / 3.0;
            System.out.println("The average is " + average);
            System.out.println(); //new blank line

            //asking user for another set of average
            System.out.println("Would you like to average " +
                    "another set of test scores?");
            System.out.print("Enter Y for yes or N for no: ");
            input = keyboard.nextLine(); // read a line
            repeat = input.charAt(0); //getting first character

        } while (repeat == 'Y' || repeat == 'y');
    }
}
