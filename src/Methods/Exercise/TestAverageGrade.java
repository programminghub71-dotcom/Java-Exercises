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
       //collect five test scores and store them in variables
        double score1 = getTestScore(1);
        double score2 = getTestScore(2);
        double score3 = getTestScore(3);
        double score4 = getTestScore(4);
        double score5 = getTestScore(5);


        //average calculation
        double average = calcAverage(score1, score2, score3, score4, score5);

        //displaying results
        displayResult(score1, score2, score3, score4, score5, average);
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

    /**
     * The determineGrade accept a test score as an
     * argument and return a grade for the score.
     * @param testScore score for the test.
     * @return letter grade.
     */
    public static char determineGrade(double testScore){
        if (testScore < 60)
            return 'F';
        if (testScore < 70)
            return 'D';
        if (testScore < 80)
            return 'C';
        if (testScore < 90)
            return 'B';

        return 'A';
    }

    /**The displayResults accepts five scores and
     *display their output
     *@param score1 first score.
     *@param score2 second score.
     *@param score3 third score.
     *@param score4 fourth score.
     *@param score5 fifth score.
     *@param average average score*/
    private static void displayResult(double score1,
                                      double score2,
                                      double score3,
                                      double score4,
                                      double score5,
                                      double average){
        //displaying results with the determineGrade method
        System.out.println("Grade for Test 1: " +
                determineGrade(score1));
        System.out.println("Grade for Test 2: " +
                determineGrade(score2));
        System.out.println("Grade for Test 3: " +
                determineGrade(score3));
        System.out.println("Grade for Test 4: " +
                determineGrade(score4));
        System.out.println("Grade for Test 5: " +
                determineGrade(score5));

        //displaying average
        System.out.println("Average test score: " + average);
    }
}
