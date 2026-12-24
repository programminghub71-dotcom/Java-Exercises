package Java_Fundamentals;

import java.util.Scanner;
/** This program calculates an employee payroll */

public class Payroll {
    public static void main(String[] args){
        //name, hours worked, hourly pay rate
        // and gross pay of the employee
        String name;
        int hours;
        double payRate, grossPay;

        //scanner object for reading input
        Scanner input = new Scanner(System.in);

        //employee name
        System.out.print("What's your name: ");
        name = input.nextLine();

        //number of worked hours
        System.out.print("How many hours did you work this week: ");
        hours = input.nextInt();

        //hourly pay rate
        System.out.print("What's your hourly pay rate: ");
        payRate = input.nextDouble();

        //gross pay calculation
        grossPay = hours * payRate;

        //displaying information results about payroll
        System.out.println("Hello " + name);
        System.out.println("Your gross pay is $" + grossPay);

    }
}
