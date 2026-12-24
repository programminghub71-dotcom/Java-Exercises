/*6. Time Calculator
Write a program that asks the user to enter a number of seconds.
• There are 60 seconds in a minute. If the number of seconds
entered by the user is greater than or equal to 60,
the program should display the number of minutes in that
many seconds.
• There are 3,600 seconds in an hour. If the number of seconds
entered by the user is greater than or equal to 3,600,
the program should display the number of hours in
that many seconds.
• There are 86,400 seconds in a day. If the number of seconds
entered by the user is greater than or equal to 86,400,
the program should display the number of days in
that many seconds.
*/
package Decision_Structures.Exercise;

import java.util.Scanner;

public class TimeCalculator {
    public static void main(String[] args){
        int seconds;
        final int seconds_in_a_minute = 60;
        final int seconds_in_an_hour = 3600;
        final int seconds_in_a_day = 86400;

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter number of seconds: ");
        seconds = keyboard.nextInt();

        if (seconds >= seconds_in_a_minute) {
            double minutes = (double) seconds / seconds_in_a_minute;
            System.out.printf("Minutes: %.2f%n", minutes);
        }
        if (seconds >= seconds_in_an_hour){
            double hour = (double) seconds / seconds_in_an_hour;
            System.out.printf("Hours: %.2f%n", hour);
        }
        if (seconds >= seconds_in_a_day){
            double day = (double) seconds / seconds_in_a_day;
            System.out.printf("Days: %.2f%n", day);
        }
    }
}
