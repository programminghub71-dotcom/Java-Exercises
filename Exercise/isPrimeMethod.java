/*13. isPrime Method
A prime number is a number that is evenly divisible
only by itself and 1. For example, the number 5 is prime
because it can be evenly divided only by 1 and 5.
The number 6, however, is not prime because it can be
divided evenly by 1, 2, 3, and 6.
Write a method named isPrime, which takes an integer
as an argument and returns true if the argument is a
prime number, or false otherwise.
Demonstrate the method in a complete program.
Tip: Recall that the % operator divides one number by another,
and returns the remainder of the division.
In an expression such as num1 % num2, the % operator will
return 0 if num1 is evenly divisible by num2.
*/
package Methods.Exercise;

public class isPrimeMethod {
    public static void main(String[] args){
        //calling other methods
        boolean primeNumbers = isPrime(-4);
        System.out.println(primeNumbers);
    }

    /**
     * The isPrime method takes an integer value as
     * argument and returns true if the argument is
     * a prime number or false otherwise.
     * @param num integer value.
     */
    public static boolean isPrime(int num){
        //decision for 0, 1 and negative numbers
        //not being a prime number
        if (num <= 1) return false;

        //testing for multiple possible divisors
        for (int factor = 2; factor < num; factor++)
            //checking whether a number is evenly divisible
            if (num % factor == 0)
                return false;

        return true;
    }
}
