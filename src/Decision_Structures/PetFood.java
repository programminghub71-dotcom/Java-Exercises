package Decision_Structures;

import java.util.Scanner;

public class PetFood {
    public static void main(String[] args){
        String input; // user input
        char foodGrade; // pet food grade

        //scanner object for keyboard input
        Scanner keyboard = new Scanner(System.in);

        //prompt for pet food grade
        System.out.print("Our pet food is available in " +
                "three grades:");
        System.out.print("A, B, and C. Which do you want " +
                "pricing for? ");
        input = keyboard.nextLine();
        foodGrade = input.charAt(0);

        //selected grade pricing
        switch (foodGrade){
            case 'a': case 'A':
                System.out.println("30 cents per 1b");
                break;
            case 'b': case 'B':
                System.out.println("20 cents per 1b");
                break;
            case 'c': case 'C':
                System.out.println("15 cents per 1b");
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
}
