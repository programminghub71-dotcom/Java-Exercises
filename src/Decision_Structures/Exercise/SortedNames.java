/*7. Sorted Names
Write a program that asks the user to enter three names,
and then displays the names sorted in ascending order.
For example, if the user entered “Charlie”, “Leslie”, and “Andy”,
the program would display:
        Andy
        Charlie
        Leslie
*/
package Decision_Structures.Exercise;

import java.util.Scanner;

public class SortedNames {
    public static void main(String[] args){
        String name1, name2, name3;
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter first name: ");
        name1 = keyboard.nextLine();

        System.out.print("Enter second name: ");
        name2 = keyboard.nextLine();

        System.out.print("Enter third name: ");
        name3 = keyboard.nextLine();

        //sort names ascending order
        if (name1.compareTo(name2) <= 0 &&
                name1.compareTo(name3) <= 0){
            System.out.println((name2.compareTo(name3))
                    <= 0 ? name1 + "\n" + name2 + "\n" + name3
                    : name1 + "\n" + name3 + "\n" + name2);
        }
        else if (name2.compareTo(name1) <= 0 &&
                name2.compareTo(name3) <= 0){
            System.out.println((name1.compareTo(name3) <= 0)
                    ? name2 + "\n" + name1 + "\n" + name3 :
                    name2 + "\n" + name3 + "\n" + name1);
        }
        else{
            System.out.println((name1.compareTo(name2) <= 0) ?
                name3 + "\n" + name1 + "\n" + name2 :
                    name3 + "\n" + name2 + "\n" + name1);
        }
    }
}
