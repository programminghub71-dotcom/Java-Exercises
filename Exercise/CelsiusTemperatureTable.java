/*6. Celsius Temperature Table
The formula for converting a temperature from
Fahrenheit to Celsius is
C = 5/9(F - 32)
where F is the Fahrenheit temperature and C is the Celsius
temperature. Write a method named celsius that accepts a
Fahrenheit temperature as an argument. The method
should return the temperature, converted to Celsius.
Demonstrate the method by calling it in a loop that
displays a table of the Fahrenheit temperatures 0 through 20
and their Celsius equivalents.
*/
package Methods.Exercise;

public class CelsiusTemperatureTable {
    public static void main(String[] args){
        //calling methods
        for (int count = 0; count <= 20; count++ ){
            double fahrenheit = celsius(count);
            System.out.printf("Fahrenheit: %.2f F \t\t " +
                    "Celsius: %.2f C%n", (double)count, fahrenheit);
        }
    }

    /**The celsius method accepts a fahrenheit temperature
     *as an argument and return the temperature converted
     *to celsius.
     *@param fahrenheit temperature value
     *@return celsius*/
    public static double celsius(double fahrenheit){
        return  (double) 5 / 9 * (fahrenheit - 32);
    }
}
