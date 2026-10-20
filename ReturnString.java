/**This program demonstrates a method that
 *return a reference to a String object.*/

package Methods;

public class ReturnString {
    public static void main(String[] args){
        String customerName = fullName("John", "Martin");

        System.out.println(customerName);
    }

    /**The fullName method accepts two String argument
     *containing first and last name. It concatenates
     *them into a single String object.
     *@param first The first name.
     *@param last The last name.
     *@return A reference to a String object containing
     *the first and the last*/
    public static String fullName(String first, String last){
        String name = first + " " + last;
        return name;
    }
}
