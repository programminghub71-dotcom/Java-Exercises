/*1. showChar Method
Write a method named showChar. The method should accept
two arguments: a reference to a String object and an integer.
The integer argument is a character position within the
String, with the first character being at position 0.
When the method executes, it should display the character
at that character position.
Here is an example of a call to the method:

showChar("New York", 2);

In this call, the method will display the character w
because it is in position 2. Demonstrate
the method in a complete program.
*/
package Methods.Exercise;

public class ShowCharMethod {
    public static void main(String[] args){
     //calling method
        String text = showChar("New York", 2);
        System.out.println(text);
    }
    /**The showChar Method accepts two arguments string
     *and integer and return it value.
     *@param text The String object reference.
     *@param character The character position which is an integer.
     **/
    public static void showChar(String text, int character){
        //display the character at the specified position
        System.out.println(text.charAt(character));
    }
}
