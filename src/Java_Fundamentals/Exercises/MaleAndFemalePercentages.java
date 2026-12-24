/*14. Male and Female Percentages
Write a program that asks the user for the number of males
and the number of females registered in a class.
The program should display the percentage of males
and females in the class.
Hint: Suppose there are 8 males and 12 females in a class.
There are 20 students in the class.
The percentage of males can be calculated as 8 / 20 = 0.4 or 40%.
The percentage of females can be calculated as
12 / 20 = 0.6, or 60%.
*/
package Java_Fundamentals.Exercises;

import java.util.Scanner;

public class MaleAndFemalePercentages {
    public static void main(String[] args){
        int males, females, totalStudents;
        double malesPercentage, femalesPercentage;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of males: ");
        males = input.nextInt();

        System.out.print("Enter the number of females: ");
        females = input.nextInt();

        totalStudents = (males + females);

        malesPercentage = (double) males / totalStudents * 100;
        femalesPercentage = (double) females / totalStudents * 100;

        System.out.printf("Males Percentage: %.2f%%%n",
                malesPercentage);
        System.out.printf("Females Percentage: %.2f%%%n",
                femalesPercentage);

    }
}
