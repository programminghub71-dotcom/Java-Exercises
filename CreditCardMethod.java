package Methods;

import javax.swing.*;

/**This program uses two void methods*/
public class CreditCardMethod {
    public static void main(String[] args){
        double salary; //annual salary
        int creditRating; //credit rating
        String input; //user input hold

        //getting user annual salary
        input = JOptionPane.showInputDialog("What is your " +
                "annual salary?");
        salary = Double.parseDouble(input);

        //getting user credit rating from 1 to 10
        input = JOptionPane.showInputDialog("On the scale of " +
                "1 through 10, what is your credit rating?\n" +
                "(10 = excellent, 1 = very bad)");
        creditRating = Integer.parseInt(input);

        //Qualification decision for salary more than 20000
        if (salary >= 20000 && creditRating >= 7)
            qualify();
        else
            noQualify();

        System.exit(0);
    }

    /**The qualify method informs the user that
     * he or she qualifies for the credit card. */
    public static void qualify(){
        JOptionPane.showMessageDialog(null,
                "Congratulations! " +
                        "You qualify for the credit card!");
    }


    /**The noQualify method informs the user that
     * he or she does not qualify for the credit card. */
    public static void noQualify(){
        JOptionPane.showMessageDialog(null,
                "I'm sorry. You do not qualify " +
                        "for the credit card.");
    }
}
