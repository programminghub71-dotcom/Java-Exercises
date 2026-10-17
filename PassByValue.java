package Methods;

/**This program demonstrates that only a copy
 *of an argument is passed into a method*/
public class PassByValue {
    public static void main(String[] args){
        int number = 99; //number starts with 99

        //display the value in the number
        System.out.println("number is " + number);

        //call changeMe method, passing the value
        //in the number as argument
        changeMe(number);

        //display the value in number again.
        System.out.println("number is " + number);
    }
}
