package Repetition_Structures;

import javax.swing.*;

/**This program calculates the number of
 *soccer teams that a youth league may create
 *from the number of available players.
 * Input validation is demonstrated with
 * while loops.*/
public class SoccerTeamsInputValidation {
    public static void main(String[] args){
        final int MIN_PLAYERS = 9; //minimum players per team
        final int MAX_PLAYERS = 15; //maximum players per team

        //number of players, players per team,
        // teams and leftover players
        int players, teamSize, teams, leftOver;

        String input; //user input to hold

        //getting number of players per team
        input = JOptionPane.showInputDialog("Enter the number " +
                "players per team.");
        teamSize = Integer.parseInt(input);

        //input validation for number of players per team entered
        while (teamSize < MIN_PLAYERS || teamSize > MAX_PLAYERS){
            input = JOptionPane.showInputDialog("The number must " +
                    "be at least " + MIN_PLAYERS + " and no more " +
                    "than " + MAX_PLAYERS + ".\nEnter the number " +
                    "of players.");
            teamSize = Integer.parseInt(input);
        }

        //getting number of available players
        input = JOptionPane.showInputDialog("Enter the number of " +
                "available players.");
        players = Integer.parseInt(input);

        //input validation for available number of players
        while (players < 0){
            input = JOptionPane.showInputDialog("Enter 0 or " +
                    "greater.");
            players = Integer.parseInt(input);
        }

        //number of teams calculation
        teams = players / teamSize;

        //number of leftOver players calculation
        leftOver = players % teamSize;

        //results
        JOptionPane.showMessageDialog(null,
                "There will be " + teams + " teams with " +
                        leftOver + " players left over.");

        System.exit(0);
    }
}
