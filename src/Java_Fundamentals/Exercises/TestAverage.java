/*10. Test Average
Write a program that asks the user to enter
three test scores. The program should display
each test score, as well as the average of the scores.
*/
package Java_Fundamentals.Exercises;

import java.util.Scanner;

public class TestAverage {
    public static void main(String[] args){
        double testScore1, testScore2, testScore3;
        double average;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first test score: ");
        testScore1 = input.nextDouble();

        System.out.print("Enter the second test score: ");
        testScore2 = input.nextDouble();

        System.out.print("Enter the third test score: ");
        testScore3 = input.nextDouble();

        average = (testScore1 + testScore2 + testScore3) / 3;

        System.out.println("First Test Score: " + testScore1);
        System.out.println("Second Test Score: " + testScore2);
        System.out.println("Third Test Score: " + testScore3);
        System.out.println("Test Scores Average: " + average);
    }
}
