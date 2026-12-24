package Methods;

/**This program demonstrates that String arguments
 *cannot be changed.*/
public class PassString {
    public static void main(String[] args){
        // create a string object containing "Shakespeare".
        // the name variable references the object.
        String name = "Shakespeare";

        //display the string referenced by the name variable
        System.out.println("In main, the name is " + name);

        //call the changeName method, passing the
        //contents of the name variable as an argument.
        changeName(name);

        //Display the String referenced by the name variable.
        System.out.println("Back in main, the name is " + name);
    }

    /**The changeName method accepts a String as
     *its argument and assigns the str parameter
     *to a new String*/
    public static void changeName(String str){
        //create a String object containing "Dickens".
        //assigns it address to the str parameter variable.
        str = "Dickens";

        //display the String referenced by str.
        System.out.println("In changeName, the name " +
                "is now " + str);
    }
}
