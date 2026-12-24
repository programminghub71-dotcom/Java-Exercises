/*3. Body Mass Index
Write a program that calculates and displays a
person’s body mass index (BMI). The BMI is often used
to determine whether a person with a sedentary lifestyle
 is overweight or underweight for his or her height.
A person’s BMI is calculated with the following formula:
BMI = Weight * 703 / Height2
where weight is measured in pounds and height
is measured in inches.
The program should display a message indicating
whether the person has optimal weight, is underweight, or is
overweight.
A sedentary person’s weight is considered optimal
if his or her BMI is between 18.5 and 25.
If the BMI is less than 18.5,
the person is considered underweight.
If the BMI value is greater than 25,
the person is considered overweight.
*/
package Decision_Structures.Exercise;

import java.util.Scanner;

/**This program calculates body mass index*/
public class BodyMassIndex {
    public static void main(String[] args){
        double weight, height, BMI;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter your weight in pounds: ");
        weight = keyboard.nextDouble();

        System.out.print("Enter your height in inches: ");
        height = keyboard.nextDouble();

        //calculations
        BMI = weight * 703 / Math.pow(height, 2);
        System.out.printf("Your BMI is %.1f%n", BMI);

        //conditions for overweight,
        // underweight and optimal weight
        if (BMI >= 18.5 && BMI <= 25)
            System.out.println("You have an optimal weight");
        else if (BMI < 18.5)
            System.out.println("You're underweight");
        else
            System.out.println("You're overweight");
    }
}
