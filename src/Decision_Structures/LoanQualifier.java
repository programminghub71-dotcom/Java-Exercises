package Decision_Structures;

import javax.swing.*;

/**This program demonstrate a nested if statement*/
public class LoanQualifier {
    public static void main(String[] args){
        //annual salary and years at current job
        double salary, yearsOnJob;
        String input;

        //user annual salary
        input = JOptionPane.showInputDialog
                ("Enter your annual salary.");
        salary = Double.parseDouble(input);

        //number of years at current job
        input = JOptionPane.showInputDialog("Enter number of years at " +
                "current job.");
        yearsOnJob = Double.parseDouble(input);

        //qualification of loan condition
        if (salary >= 30000){
            if (yearsOnJob >= 2){
                JOptionPane.showMessageDialog(null,
                        "You qualify for the loan.");
            }
            else {
                JOptionPane.showMessageDialog(null,
                        "You must have been on your " +
                                "current job for at least " +
                                "two years to qualify.");
            }
        }
        else {
            JOptionPane.showMessageDialog(null,
                    "You must earn at least $30000 " +
                            "per year to qualify.");
        }

        System.exit(0);
    }
}
