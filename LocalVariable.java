package Methods;

/**This program demonstrates that two methods may have
 *local variables with the same name*/
public class LocalVariable {
    public static void main(String[] args){
        texas();
        california();
    }

    /**The texas method has a local variable named birds.*/
    public static void texas(){
        int birds = 5000;

        System.out.println("In texas there are " + birds +
                " birds.");
    }
}
