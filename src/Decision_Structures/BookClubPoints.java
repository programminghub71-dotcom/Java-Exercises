/*16. Book Club Points
Serendipity Booksellers has a book club that awards points
to its customers based on the number of books purchased
each month. The points are awarded as follows:

• If a customer purchases 0 books, he or she earns 0 points.
• If a customer purchases 1 book, he or she earns 5 points.
• If a customer purchases 2 books, he or she earns 15 points.
• If a customer purchases 3 books, he or she earns 30 points.
• If a customer purchases 4 or more books, he or she earns
60 points.

Write a program that asks the user to enter the
number of books that he or she has purchased this month
and then displays the number of points awarded.
*/
package Decision_Structures;

import java.util.Scanner;

public class BookClubPoints {
    public static void main(String[] args){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the number of books purchased " +
                "for this month: ");
        int numberOfBooks = keyboard.nextInt();

//        int points = switch (numberOfBooks) {
//            case 0 -> 0;
//            case 1 -> 5;
//            case 2 -> 15;
//            case 3 -> 30;
//            default -> 60;
//        };

        int points;
        switch (numberOfBooks){
            case 0:
                points = 0;
                break;

            case 1:
                points = 5;
                break;

            case 2:
                points = 15;
                break;

            case 3:
                points = 30;
                break;

            default:
                points = 60;
        }
        System.out.println("Number of points awarded for " +
                "book purchased: " + points);
    }
}
