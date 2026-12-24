package Methods;

/**This program demonstrate a value-returning method*/
public class ValueReturn {
    public static void main(String[] args){
        int total, value1 = 20, value2 = 40;

        //call the sum method, passing the content
        //of value1 and value2 as argument. Assign
        //the return value to the total value
        total = sum(value1, value2);

        //display the contents of all these variables.
        System.out.println("The sum of " + value1 +
                " and " + value2 + " is " + total);
    }

    /**The sum method returns the sum of its two parameters.
     *@param num1 the first number to be added.
     *@param num2 the second number to be added.
     *@return the sum of num1 and num2*/

    public static int sum(int num1, int num2){
        int result; //local variable

        //assigning the value num1 and num2 to result
        result = num1 + num2;

        //returning the value in the result variable
        return result;
    }
}
