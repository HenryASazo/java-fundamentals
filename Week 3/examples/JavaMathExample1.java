import java.util.Scanner;

public class JavaMathExample1 {
    /*****************************************************************/
    // PROMPT: Ask the user to enter two integers, a and b.
    // Use both of the integers as well as the Math Class to solve
    // for the hypotenuse ( variable c ) of a triangle.

    // FORMULA: c = √a^2 + b^2
    /******************************************************************/
    public static void main(String[] args) {
        // Variables
        double a, b, c;
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter two integers
        System.out.print("Enter the first integer (a): ");
        a = sc.nextInt();

        System.out.print("Enter the second integer (b): ");
        b = sc.nextInt();

        // Calculate the hypotenuse using the Math class
        double tempa, tempb, tempc;
        tempa = Math.pow(a, 2);
        tempb = Math.pow(b, 2);
        tempc = tempa + tempb;

        c = Math.sqrt(tempc);

        // Display the result
        System.out.println("The hypotenuse (c) is: " + c);

        // Close the scanner
        sc.close();

    }

}
