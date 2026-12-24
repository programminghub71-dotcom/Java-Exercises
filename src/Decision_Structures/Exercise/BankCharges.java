/*15. Bank Charges
A bank charges a base fee of $10 per month,
plus the following check fees for a commercial
checking account:

$.10 each for less than 20 checks
$.08 each for 20–39 checks
$.06 each for 40–59 checks
$.04 each for 60 or more checks

Write a program that asks for the number of checks
written for the month. The program should then calculate
and display the bank’s service fees for the month.
*/
package Decision_Structures.Exercise;

import java.util.Scanner;

public class BankCharges {
    public static void main(String[] args){
        final int baseFeePerMonth = 10;

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter number of checks written " +
                "for the month: ");
        int checks = keyboard.nextInt();

        double serviceFee;
        if (checks < 20){
            serviceFee = baseFeePerMonth + (checks * 0.10);
            System.out.printf("Bank service fee: $%.2f",
                    serviceFee);
        }
        else if (checks >= 20 && checks <= 39){
            serviceFee = baseFeePerMonth + (checks * 0.08);
            System.out.printf("Bank service fee: $%.2f",
                    serviceFee);
        }
        else if (checks >= 40 && checks <= 59){
            serviceFee = baseFeePerMonth + (checks * 0.06);
            System.out.printf("Bank service fee: $%.2f",
                    serviceFee);
        }
        else {
            serviceFee = baseFeePerMonth + (checks * 0.04);
            System.out.printf("Bank service fee: $%.2f",
                    serviceFee);
        }
    }
}
