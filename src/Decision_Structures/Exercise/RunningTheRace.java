/*11. Running the Race
Write a program that asks for the names of three runners
and the time, in minutes, it took each of them to finish a race.
The program should display the names of the runners in the
order that they finished.
*/
package Decision_Structures.Exercise;

import java.util.Scanner;

public class RunningTheRace {
    public static void main(String[] args){
        String name1, name2, name3;
        double time1, time2, time3;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter first name: ");
        name1 = keyboard.nextLine();

        System.out.print("Enter the time of first name: ");
        time1 = keyboard.nextDouble();
        keyboard.nextLine();

        System.out.print("Enter second name: ");
        name2 = keyboard.nextLine();

        System.out.print("Enter the time of second name: ");
        time2 = keyboard.nextDouble();
        keyboard.nextLine();

        System.out.print("Enter third name: ");
        name3 = keyboard.nextLine();

        System.out.print("Enter the time of third name: ");
        time3 = keyboard.nextDouble();
        keyboard.nextLine();

        //condition
        if (time1 <= time2 && time1 <= time3){
            if (time2 <= time3)
                System.out.println(name1 + '\n' + name2 + '\n'
                        + name3);
            else
                System.out.println(name1 + '\n' + name3 + '\n'
                        + name2);
        }
        else if (time2 <= time1 && time2 <= time3){
            if (time1 <= time3)
                System.out.println(name2 + '\n' + name1 + '\n'
                        + name3);
            else
                System.out.println(name2 + '\n' + name3 + '\n'
                        + name1);
        }
        else {
            if (time1 <= time2)
                System.out.println(name3 + '\n' + name1 + '\n'
                        + name2);
            else
                System.out.println(name3 + '\n' + name2 + '\n'
                        + name1);
        }
    }
}
