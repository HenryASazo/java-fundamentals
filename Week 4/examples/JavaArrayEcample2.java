import java.util.*;

public class JavaArrayEcample2 {
    /******************************************/
    // Write a program that takes
    // an array of integers and calculates
    // the number of occurrences of a target number
    // inputted by a user.
    /******************************************/
    public static void main(String[] args) {
        int[] numbers = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }; // array of 10 elements
        Scanner s = new Scanner(System.in); // Scanner object
        System.out.println("Enter the target number 0-10: "); // Prompt user to enter target number/
        int target = s.nextInt(); // Read the target number
        int count = 0; // Counter for the number of occurrences of target

        // Inplementing random number generation
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 11);
        }

        // Counting the number of occurrences of target
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                count++;
            }
        }

        // Output the number of occurrences of target
        System.out.println("Number " + target + " appears " + count + " times in the array.");

        // Output the array
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Value: " + numbers[i] + " at index: " + i);
        }
    }
}
