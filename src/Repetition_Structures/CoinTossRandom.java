package Repetition_Structures;

import java.util.Random;

/**This program stimulate 10 tosses of a coin.*/
public class CoinTossRandom {
    public static void main(String[] args){
        //random class object
        Random rand = new Random();

        //stimulate coin toss
        for (int count = 0; count < 10; count++){
            if (rand.nextInt(2) == 0)
                System.out.println("Tails");
            else
                System.out.println("Heads");
        }
    }
}
