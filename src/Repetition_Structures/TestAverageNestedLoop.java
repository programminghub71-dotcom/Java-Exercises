package Repetition_Structures;

import java.util.Scanner;

/**This program demonstrates a nested loop.*/
public class TestAverageNestedLoop {
    public static void main(String[] args){
        int numStudents, //number of students
            numTests,  //number of tests per student
            score, //test score
            total; //accumulator for test scores

        double average; //average test score

        //scanner object for keyboard input
        Scanner keyboard = new Scanner(System.in);

        //getting number of students
        System.out.print("How many students do you have? ");
        numStudents = keyboard.nextInt();

        //getting number of test scores per student
        System.out.print("How many test scores per students? ");
        numTests = keyboard.nextInt();

        // process all students
        for (int student = 1; student <= numStudents; student++){
            total = 0; //accumulator set to zero

            //get test scores for students
            System.out.println("Student number " + student);
            System.out.println("__________________________");
            for (int test = 1; test <= numTests; test++){
                System.out.print("Enter score " + test + ": ");
                score = keyboard.nextInt();
                total += score; //adding score to total
            }

            //average calculation and display
            average = total / numTests;
            System.out.printf("The average for student %d is " +
                    "%.1f.\n\n", student, average);
        }
    }
}
