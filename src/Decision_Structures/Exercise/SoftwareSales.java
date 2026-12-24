/*8. Software Sales
A software company sells a package that retails for $99.
Quantity discounts are given according to the following table:
Quantity        Discount
10–19           20%
20–49           30%
50–99           40%
100 or more     50%
Write a program that asks the user to enter the
number of packages purchased. The program should
then display the amount of the discount (if any) and
the total amount of the purchase after the discount.
*/
package Decision_Structures.Exercise;

import java.util.Scanner;

public class SoftwareSales {
    public static void main(String[] args){
        final int packageRetailSellingPrice = 99;

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter number of packages: ");
        int num_packages = keyboard.nextInt();

        //discount calculation conditions
        if (num_packages >= 10 && num_packages <= 19){
            double purchaseAmount = packageRetailSellingPrice *
                    num_packages;
            double discountAmount = purchaseAmount * 0.2;
            double totalAmount = purchaseAmount - discountAmount;
            System.out.printf("Discount: %.2f%n", discountAmount);
            System.out.printf("Total: %.2f%n", totalAmount);
        }
        else if (num_packages >= 20 && num_packages <= 49){
            double purchaseAmount = packageRetailSellingPrice *
                    num_packages;
            double discountAmount = purchaseAmount * 0.3;
            double totalAmount = purchaseAmount - discountAmount;
            System.out.printf("Discount: %.2f%n", discountAmount);
            System.out.printf("Total: %.2f%n", totalAmount);
        }
        else if (num_packages >= 50 && num_packages <= 99){
            double purchaseAmount = packageRetailSellingPrice *
                    num_packages;
            double discountAmount = purchaseAmount * 0.4;
            double totalAmount = purchaseAmount - discountAmount;
            System.out.printf("Discount: %.2f%n", discountAmount);
            System.out.printf("Total: %.2f%n", totalAmount);
        }
        else if (num_packages >= 100){

            double purchaseAmount = packageRetailSellingPrice *
                    num_packages;
            double discountAmount = purchaseAmount * 0.5;
            double totalAmount = purchaseAmount - discountAmount;
            System.out.printf("Discount: %.2f%n", discountAmount);
            System.out.printf("Total: %.2f%n", totalAmount);
        }
        else {
            System.out.println("No discount");
        }
    }
}
