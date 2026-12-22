/*15. Even/Odd Counter
You can use the following logic to determine whether
a number is even or odd:
        if ((number % 2) == 0)
        {
            // The number is even.
        }
        else
        {
            // The number is odd.
        }
Write a program with a method named isEven that accepts
an int argument. The method should return true if the
argument is even, or false otherwise. The program’s main method
should use a loop to generate 100 random integers.
It should use the isEven method to determine whether each
random number is even, or odd. When the loop is finished,
the program should display the number of even numbers
that were generated, and the number of odd numbers.
*/

package Methods.Exercise;

import java.util.Random;

public class EvenOddCounter {
    public static void main(String[] args){
        //creating a random object
        Random randomNumbers = new Random();

        //storing random numbers in a variable
        int numbers = randomNumbers.nextInt(100) + 1;

        //declaring even or odd variables
        int evenCount = 0, oddCount = 0;
    }

    /**The isEven method accepts an integer argument
     *and return true if an argument is even or false
     *otherwise.
     *@param  num integer value*/
    public static boolean isEven(int num){
        return num % 2 == 0;
    }
}
