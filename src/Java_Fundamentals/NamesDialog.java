package Java_Fundamentals;

import javax.swing.*;

/**This program demonstrates using dialogs
 * with JOptionPane*/
public class NamesDialog {
    public static void main(String[] args){
        //first name, last name and
        // middle name declarations
        String firstName, middleName, lastName;

        //names input with JOptionPane.showInputDialog
        firstName = JOptionPane.showInputDialog("What's your " +
                "first name? ");

        middleName = JOptionPane.showInputDialog("What's your " +
                "middle name? ");

        lastName = JOptionPane.showInputDialog("What's your " +
                "last name? ");

        //greeting message with JOptionPane.showMessageDialog
        JOptionPane.showMessageDialog(null,
                "Hello " + firstName + " " +
                        middleName + " " + lastName);

        System.exit(0);
    }
}
