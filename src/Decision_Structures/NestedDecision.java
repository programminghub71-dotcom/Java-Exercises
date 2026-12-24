package Decision_Structures;

import javax.swing.*;

/**This program asks the user to enter a numeric test
 score and displays a letter grade for the score.
 The program uses nested decision structures
 to determine the grade*/
public class NestedDecision {
    public static void main(String[] args){
        int testScore; // numeric test score
        String input; // user input

        //getting numeric test score
        input = JOptionPane.showInputDialog
                ("Enter your numeric test score " +
                        "and I will tell you the grade: ");

        testScore = Integer.parseInt(input);

        //display grade
        if (testScore < 60)
            JOptionPane.showMessageDialog
                (null, "Your grade is F.");
        else
            if (testScore < 70)
                JOptionPane.showMessageDialog
                        (null,
                                "Your grade is D.");
            else
                if (testScore < 80)
                    JOptionPane.showMessageDialog
                            (null,
                                    "Your grade is C.");
                else
                    if (testScore < 90)
                        JOptionPane.showMessageDialog
                                (null,
                                "Your grade is B.");
                    else
                        JOptionPane.showMessageDialog
                                (null,
                                        "Your grade is A.");

       System.exit(0);
    }
}
