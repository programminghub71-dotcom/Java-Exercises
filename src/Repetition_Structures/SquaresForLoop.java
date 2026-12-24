package Repetition_Structures;

/**This program demonstrates for loop for squares*/
public class SquaresForLoop {
    public static void main(String[] args){
        int number; //loop control variable

        System.out.println("Number  \t Number Squared");
        System.out.println("_____________________");

        //loop condition
        for (number = 1; number <= 10; number++)
            System.out.println(number + "\t\t\t\t"
                    + number * number);
    }
}
