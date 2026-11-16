/*7. Test Average and Grade
Write a program that asks the user to enter five test scores.
The program should display a letter grade for each score and
the average test score.
Write the following methods in the program:
• calcAverage—This method should accept five test scores
as arguments and return the average of the scores.

• determineGrade—This method should accept a test score as
an argument and return a letter grade for the score,
based on the following grading scale:

Score               Letter Grade
90–100                  A
80–89                   B
70–79                   C
60–69                   D
Below 60                F
*/

package Methods.Exercise;

import java.util.Scanner;

public class TestAverageGrade {
    //scanner at class level
    private static final Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args){
        //calling methods
        //asking for test scores in a loop.
        double testScore = 0;
        for (int count = 1; count <= 5; count++){
            double scores = getTestScore(count);
            testScore += scores;
        }

        //variable declaration for scores
        double score1 = 0, score2 = 0, score3 = 0, score4 = 0, score5 = 0;

        //average calculation
        double average = calcAverage(score1, score2, score3, score4, score5);
    }

    /**The getTestScore ask for test scores by the user.
     *@param testScore for entering test score.
     *@return the value*/
    public static double getTestScore(int testScore){
        System.out.print("Enter score for test " + testScore + ": ");
        return keyboard.nextDouble();
    }

    /**The calcAverage method accept five test scores as
     *argument and return the average.
     *@param score1 test score number one.
     *@param score2 test score number two.
     *@param score3 test score number three.
     *@param score4 test score number four.
     *@param score5 test score number five.
     *@return average of the five scores.*/
    public static double calcAverage(double score1, double score2,
                                     double score3, double score4,
                                     double score5){
        return (score1 + score2 + score3 + score4 + score5) / 5.0;
    }
}
