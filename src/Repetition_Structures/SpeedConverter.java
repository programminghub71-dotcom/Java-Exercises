package Repetition_Structures;

/**This program displays a table of speeds in
 *kph converted to mph*/
public class SpeedConverter {
    public static void main(String[] args){
        // constant variables
        final int STARTINGVALUE = 60;
        final int ENDINGVALUE = 130;
        final int INCREMENT = 10;

        System.out.println("KPH \t MPH");
        System.out.println("___________");
        for (int kph = STARTINGVALUE; kph <= ENDINGVALUE;
             kph += INCREMENT){
            double mph = kph * 0.6214;
            System.out.printf("%d\t\t%.1f\n", kph, mph);
        }
    }
}
