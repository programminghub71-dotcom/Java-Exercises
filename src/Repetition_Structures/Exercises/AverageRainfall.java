/*8. Average Rainfall
Write a program that uses nested loops to collect data
and calculate the average rainfall over a period of years.
First the program should ask for the number of years.
The outer loop will iterate once for each year.
The inner loop will iterate 12 times, once for each month.
Each iteration of the inner loop will ask the user
for the inches of rainfall for that month.
After all iterations, the program should display the
number of months, the total inches of rainfall, and
the average rainfall per month for the entire period.
Input Validation: Do not accept a number less than
1 for the number of years.
Do not accept negative numbers for the monthly rainfall.
*/
package Repetition_Structures.Exercises;

import java.util.Scanner;

public class AverageRainfall {
    public static void main(String[] args){
        // creating scanner object
        Scanner keyboard = new Scanner(System.in);

        //asking for number of years
        System.out.print("Enter the number of years: ");
        int numberOfYears = keyboard.nextInt();

        //validating number of years
        while (numberOfYears < 1){
            System.out.print("Years should be at least one." +
                    "\nEnter the number of years again: ");

            numberOfYears = keyboard.nextInt();
        }

        //variables initialization
        int totalMonths = 0, totalRainFall = 0;
        final int monthsInAYear = 12;

        //outer loop for each year
        for (int year = 1; year <= numberOfYears; year++){

            // inner loop for each months
            for (int month = 1; month <= monthsInAYear; month++){

                //asking for monthly rainfall
                System.out.print("Enter the rainfall inches for " +
                        "year " + year + " in month " + month
                        + ": ");
                double monthlyRainfall = keyboard.nextDouble();

                //validating monthly rainfall
                while (monthlyRainfall < 0){
                    System.out.print("Monthly rainfall cannot be " +
                            "less than 0. " +
                            "\nEnter the rainfall inches for year " +
                            year + " in month " + month + ": ");

                    monthlyRainfall = keyboard.nextDouble();
                }

                //increasing monthly rainfall
                totalRainFall += monthlyRainfall;

                //increasing total months in the year
                totalMonths++;
            }
        }
        //average calculations
        double averageRainfall = totalRainFall / totalMonths;

        //results display
        System.out.println("Average Rainfall");
        System.out.println("_________________");
        System.out.println("Total number of months: " + totalMonths);
        System.out.printf("Total inches of rainfall: %.2f%n",
                totalRainFall);
        System.out.printf("Average rainfall per month: %.2f%n",
                averageRainfall);
    }
}

