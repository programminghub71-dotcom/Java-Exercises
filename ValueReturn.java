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
}
