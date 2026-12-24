package Repetition_Structures;

import java.util.Scanner;

/**This program calculates the total number of points
 *a soccer team earned over a series of games. The
 *user enters a series of point values, then -1
 *when finished.*/
public class SoccerPointsSentinel {
    public static void main(String[] args){
        //game points and accumulator
        int points, totalPoints = 0;

        //keyboard input
        Scanner keyboard = new Scanner(System.in);

        //general instruction display
        System.out.println("Enter the number of points your team");
        System.out.println("has earned for each game this season.");
        System.out.println("Enter -1 when finished.");

        //getting first number of points
        System.out.print("Enter game points or -1 to end: ");
        points = keyboard.nextInt();

        //points accumulation until -1 is
        //entered to finished the program
        while (points != -1){
            //add points to total points
            totalPoints += points;

            //get next number of points
            System.out.print("Enter game points or -1 to end: ");
            points = keyboard.nextInt();
        }

        // total points display
        System.out.println("The total points are " + totalPoints);
    }
}
