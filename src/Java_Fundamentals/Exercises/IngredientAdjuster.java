/*17. Ingredient Adjuster
A cookie recipe calls for the following ingredients:
• 1.5 cups of sugar
• 1 cup of butter
• 2.75 cups of flour
The recipe produces 48 cookies with these amounts of
the ingredients. Write a program that asks the user
how many cookies he or she wants to make,
and then displays the number of cups of each ingredient
needed for the specified number of cookies.
*/
package Java_Fundamentals.Exercises;

import java.util.Scanner;

public class IngredientAdjuster {
    public static void main(String[] args){
        final double cupsOfSugar, cupsOfFlour;
        final int cupOfButter, cookies;

        cupsOfSugar = 1.5; cupsOfFlour = 2.75;
        cupOfButter = 1; cookies = 48;

        Scanner input = new Scanner(System.in);
        System.out.print("How many cookies do you want to make? ");

        int numberOfCookies = input.nextInt();

        double sugarPerCookieNeeded = (cupsOfSugar / cookies) *
                numberOfCookies;

        double flourPerCookieNeeded = (cupsOfFlour / cookies) *
                numberOfCookies;

        double butterPerCookieNeeded = ((double) cupOfButter / cookies) *
                numberOfCookies;

        System.out.printf("Sugar needed: %.2f%n",
                sugarPerCookieNeeded);
        System.out.printf("Butter needed: %.2f%n",
                butterPerCookieNeeded);
        System.out.printf("Flour needed: %.2f%n",
                flourPerCookieNeeded);

    }
}
