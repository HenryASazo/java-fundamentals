public class JavaArrayExample3 {
    /******************************************/
    // Write a program that takes an array of integers
    // and calculates the maximum and minimum of its elements.
    /******************************************/
    public static void main(String[] args) {
        int[] numbers = { 15, 42, 7, 89, 23, 56 };
        int max = 0;
        int min = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}
