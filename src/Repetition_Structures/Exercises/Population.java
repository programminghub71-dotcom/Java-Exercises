/*9. Population
Write a program that will predict the size of a population
of organisms. The program should ask for the starting number
of organisms, their average daily population increase
(as a percentage), and the number of days they will multiply.
For example, a population might begin with two organisms,
have an average daily increase of 50 percent, and will be
allowed to multiply for seven days.
The program should use a loop to display the size of
the population for each day.

Input Validation: Do not accept a number less than 2 for
the starting size of the population.
Do not accept a negative number for average daily population
increase.
Do not accept a number less than 1 for the number of days
they will multiply.
*/
package Repetition_Structures.Exercises;

import java.util.Scanner;

public class Population {
    public static void main(String[] args){
        //scanner keyboard object class
        Scanner keyboard = new Scanner(System.in);

        //asking for number of starting population
        //organism in integer and stored in double
        System.out.print("Enter the starting number of the " +
                "population organism: ");
        double populationOrganism = keyboard.nextInt();

        //validating starting population of an organism
        while (populationOrganism < 2){
            System.out.print("The starting size of the " +
                    "population should be at least two." +
                    "\nEnter the starting number of the " +
                    "population organism: ");
            populationOrganism = keyboard.nextInt();
        }

        //asking for the average daily population
        //increase in percentage
        System.out.print("Enter the average daily population " +
                "increase (as a percentage): ");
        double averageDailyPopulation = keyboard.nextDouble();

        //validating average daily population
        //increase in percentage
        while (averageDailyPopulation < 0){
            System.out.print("Average daily population " +
                    "increase cannot be negative." +
                    "\nEnter the average daily population " +
                    "increase (as a percentage): ");
            averageDailyPopulation = keyboard.nextDouble();
        }

        //asking for number of days
        System.out.print("Enter the number of days for " +
                "the population that will multiply: ");
        int numberOfDays = keyboard.nextInt();

        //validating number of days
        while (numberOfDays < 1){
            System.out.print("Number of days cannot be less zero. " +
                    "\n Enter the number of days of " +
                    "population that will multiply: ");
            numberOfDays = keyboard.nextInt();
        }

        //converting average daily population
        //percentage into decimal
        double averageDailyPopulationPercentage =
                averageDailyPopulation / 100;

        //iterate once for each day
        for (int day = 1; day <= numberOfDays; day++){
            //population increase calculation
            double populationIncrease = populationOrganism *
                    averageDailyPopulationPercentage;

            //adding current population to the population increase
            double newPopulation = populationOrganism +
                    populationIncrease;

            //displaying results of day and new population
            System.out.printf("Day %d\t\t%.2f%n",
                    day, newPopulation);

            //current population update
            populationOrganism = newPopulation;
        }
        
    }
}
