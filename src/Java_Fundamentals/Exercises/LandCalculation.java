/*6. Land Calculation
One acre of land is equivalent to 43,560 square feet.
Write a program that calculates the number of acres in
a tract of land with 389,767 square feet.
Hint: Divide the size of the tract of land by
the size of an acre to get the number of acres.*/

package Java_Fundamentals.Exercises;

public class LandCalculation {
    public static void main(String[] args){
        final int ACRE = 43560;
        int tractOfLand = 389767;
        double numberOfAcres;

        numberOfAcres = (double) tractOfLand / ACRE;
        System.out.println("Number of acres of " +
                "a tract of land is " + numberOfAcres);
    }
}
