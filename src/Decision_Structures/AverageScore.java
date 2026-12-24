package Decision_Structures;

import javax.swing.*;

/**This program demonstrate the if statement*/
public class AverageScore {
    public static void main(String[] args){
        double score1, score2, score3, average;
        String input;

        //getting first test score
        input = JOptionPane.showInputDialog("Enter test score 1:");
        score1 = Double.parseDouble(input);

        //getting second test score
        input = JOptionPane.showInputDialog("Enter test score 2:");
        score2 = Double.parseDouble(input);

        //getting first test score
        input = JOptionPane.showInputDialog("Enter test score 3:");
        score3 = Double.parseDouble(input);

        //average score calculation
        average = (score1 + score2 + score3) / 3.0;

        //display average score
        JOptionPane.showMessageDialog(null,
                "The average is " + average);

        //condition for score greater than 95
        if (average > 95)
            JOptionPane.showMessageDialog(null,
                    "That's a great score!");

        System.exit(0);
    }
}
