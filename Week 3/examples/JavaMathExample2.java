import java.util.Scanner;

public class JavaMathExample2 {
    /*****************************************************************/
    // PROMPT: Ask the user to enter a radius value r. Use this value
    // to find the Area (A), the Circumference (C) and Volume (V)

    // FORMULA:
    // -> C = 2 * PI * r
    // -> A = PI * r^2
    // -> V = (4/3) * PI * r^3
    /******************************************************************/
    public static void main(String[] args) {
        // Variables
        double r, c, a, v;
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a radius value
        System.out.print("Enter the radius (r): ");
        r = sc.nextDouble();

        // Calculate circumference, area, and volume
        c = 2 * Math.PI * r; // Circumference
        a = Math.PI * Math.pow(r, 2); // Area
        v = (4.0 / 3.0) * Math.PI * Math.pow(r, 3); // Volume

        // Display the results
        System.out.println("Circumference (C): " + c);
        System.out.println("Area (A): " + a);
        System.out.println("Volume (V): " + v);

        // Close the scanner
        sc.close();
    }
}
