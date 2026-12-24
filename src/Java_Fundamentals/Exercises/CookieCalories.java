/*8. Cookie Calories
A bag of cookies holds 40 cookies.
The calorie information on the bag claims that there are
10 servings in the bag and that a serving equals 300 calories.
Write a program that lets the user enter the number of cookies
he or she actually ate and then reports the number of total
calories consumed.*/

package Java_Fundamentals.Exercises;

import java.util.Scanner;

public class CookieCalories {
    public static void main(String[] args){
        final int bagOfCookies, servings, calories;
        bagOfCookies = 40;
        servings = 10;
        calories = 300;

        int numberOfCookies, totalCalories,
                servingPerCookie, caloriePerCookie;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of cookies: ");
        numberOfCookies = input.nextInt();

        //calculation of cookies
        servingPerCookie = bagOfCookies / servings;
        caloriePerCookie = calories / servingPerCookie;

        totalCalories = numberOfCookies * caloriePerCookie;

        System.out.println("Total calories consumed: "
                + totalCalories);
    }
}
