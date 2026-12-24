/*4. Test Scores and Grade
Write a program that has variables to hold three test scores.
The program should ask the user to enter three test scores
and then assign the values entered to the variables.
The program should display the average of the test scores
and the letter grade that is assigned for the test score average.
Use the grading scheme in the following table:

Test Score Average  Letter Grade
    90–100              A
    80–89               B
    70–79               C
    60–69               D
    Below 60            F
*/
package Decision_Structures.Exercise;

import java.util.Scanner;

public class TestScoresGrade {
    public static void main(String[] args){
        double testScore1, testScore2, testScore3,
                average;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter test score 1: ");
        testScore1 = keyboard.nextDouble();

        System.out.print("Enter test score 2: ");
        testScore2 = keyboard.nextDouble();

        System.out.print("Enter test score 3: ");
        testScore3 = keyboard.nextDouble();

        average = (testScore1 + testScore2 + testScore3) / 3;
        System.out.printf("Your average test score is %.1f%n",
                average);

        if (average < 60)
            System.out.println("Your grade is F.");
        else if (average < 70)
            System.out.println("Your grade is D.");
        else  if (average < 80)
            System.out.println("Your grade is C.");
        else if (average < 90)
            System.out.println("Your grade is B.");
        else
            System.out.println("Your grade is A.");
    }
}
