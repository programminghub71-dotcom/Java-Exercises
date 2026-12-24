/*10. Fat Gram Calculator
Write a program that asks the user to enter the
number of calories and fat grams in a food item.

The program should display the percentage of the calories
that come from fat. One gram of fat has 9 calories;therefore:
Calories from fat = Fat grams * 9

The percentage of calories from fat can be calculated as follows:
Calories from fat / Total calories

If the calories from fat are less than 30 percent of
the total calories of the food, it should
also display a message indicating the food is low in fat.

Note: The number of calories from fat cannot be greater
than the total number of calories in the food item.
If the program determines that the number of calories from fat
is greater than the number of calories in the food item,
it should display an error message
indicating that the input is invalid.
*/
package Decision_Structures.Exercise;

import java.util.Scanner;

public class FatGramCalculator {
    public static void main(String[] args){
        double calories, fatGrams, caloriesFromFat,
        caloriesFromFatPercentage, totalCalories;
        final int oneGramOfFat = 9;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter number of calories: ");
        calories = keyboard.nextDouble();

        System.out.print("Enter number of fat grams: ");
        fatGrams = keyboard.nextDouble();

        //total calories calculation
        totalCalories = calories;

        //calories from fat calculation
        caloriesFromFat = fatGrams * oneGramOfFat;

        // condition
        if (caloriesFromFat > totalCalories)
            System.out.println("Error! Invalid input");
        else {
            //percentage of calories from fat
            caloriesFromFatPercentage = caloriesFromFat /
                    totalCalories;

            System.out.printf("Calories from fat percentage: " +
                    "%.2f%%\n", caloriesFromFatPercentage * 100);

            if (caloriesFromFatPercentage < 0.30)
                System.out.println("Food is low in fat.");
        }
    }
}
