/*2. Magic Dates
The date June 10, 1960, is special because when
we write it in the following format,
the month times the day equals the year:
6/10/60
Write a program that asks the user to enter a month
(in numeric form), a day, and a two-digit year.
The program should then determine whether the
month times the day is equal to the year.
If so, it should display a message saying the date is magic.
Otherwise, it should display a message saying the
date is not magic.
*/

/**This program calculates magic dates.
 * what is a magic date?
 * calendar date where numeric month times day equal
 * last two digits of year. thus: MM/DD/YY
 * steps
 * month * day = year? how*/
package Decision_Structures.Exercise;

import java.util.Scanner;

public class MagicDate {
    public static void main(String[] args){
        int month,day, year;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a month in numeric form: ");
        month = keyboard.nextInt();

        System.out.print("Enter a day in numeric form: ");
        day = keyboard.nextInt();

        System.out.print("Enter a two-digit year" +
                " in numeric form: ");
        year = keyboard.nextInt();

        System.out.println((month * day == year) ?
                "Date is magic" : "Date is not magic");
    }
}
