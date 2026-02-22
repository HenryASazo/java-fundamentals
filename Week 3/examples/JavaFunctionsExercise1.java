import java.util.Scanner;

public class JavaFunctionsExercise1 {
    /*****************************************************************/
    // PROMPT: I want you to check whether a number is even or odd using
    // functions.
    // - Your main function will contian a message asking a user to enter
    // a value from 0-10. If this is not the case keep asking them to
    // enter a value that meets that restriction
    //
    // - Your second function should be a function that checks if the value
    // is even or odd. Should return true if even, false if odd
    //
    // - Your last function should print the value and whether it was true or
    // false
    /******************************************************************/
    public static void main(String[] args) {
        System.out.println("Please enter a value from 0-10: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        boolean condition = true;
        boolean num_check = false;
        while (condition) {
            if (num > 10 || num < 0) {
                System.out.println("Value is not in the range from 0-10: ");
                num = sc.nextInt();
            } else {
                num_check = check(num);
                condition = false;
            }
        }

        print_(num, num_check);
    }

    public static boolean check(int num) {
        return num % 2 == 0;
    }

    public static void print_(int num, boolean num_check) {
        System.out.println("The value " + num + " evaluated to " + num_check + " from our even number checker");
    }
}
