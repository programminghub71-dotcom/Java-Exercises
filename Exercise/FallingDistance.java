/*5. Falling Distance
When an object is falling because of gravity,
the following formula can be used to determine
the distance the object falls in a specific time period:
d = ½gt2
The variables in the formula are as follows:
d is the distance in meters, g is 9.8, and t is the
amount of time, in seconds, that the object has been falling.
Write a method named fallingDistance that accepts an
object’s falling time (in seconds) as an argument.
The method should return the distance, in meters,
that the object has fallen during that time interval.
Demonstrate the method by calling it in a loop that passes the
values 1 through 10 as arguments, and displays the return value.
*/
package Methods.Exercise;

public class FallingDistance {
    //constant declaration at class level
    private static final double GRAVITY = 9.8;

    public static void main(String[] args){
        //calling methods
        for (int count = 1; count <= 10; count++){
            double distance = fallingDistance(count);
            System.out.printf("Time: %d seconds \t\t " +
                    "Distance: %.2f meters%n", count, distance);
        }
    }

    /**The fallingDistance method accepts time(seconds) as
     *an argument and return the distance(meters) that the
     *object has fallen during the time interval.
     *@param time amount of time in seconds.
     *@return the distance*/
    public static double fallingDistance(double time){
        return 0.5 * GRAVITY * Math.pow(time, 2);
    }
}
