package Java_Fundamentals;

import javax.swing.*;

/** This program demonstrates the calculation
 * of a payroll system with the JOptionPane*/
public class PayrollDialog {
    public static void main(String[] args){
        String name, inputString;
        double payRate, grossPay;
        int hours;

        //user's name
        name = JOptionPane.showInputDialog("What's your name? ");

        //hours worked
        inputString = JOptionPane.showInputDialog("How many " +
                "hours did you worked this week? ");

        //hours conversion from string to int
        hours = Integer.parseInt(inputString);

        //hourly pay rate
        inputString = JOptionPane.showInputDialog("What's your " +
                "hourly pay rate? ");

        //pay rate conversion from string to double
        payRate = Double.parseDouble(inputString);

        //gross pay calculation
        grossPay = hours * payRate;

        //results display
        JOptionPane.showMessageDialog(null,
                "Hello " + name + '\n' +
                        "Your gross pay is $" + grossPay);

        System.exit(0);
    }
}
