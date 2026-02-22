public class JavaArrayExample1 {
    /******************************************/
    // Write a program that takes
    // an array of integers and calculates
    // the sum and average of its elements.

    // Sum = sum of all elements
    // Average = sum / number of elements
    /******************************************/
    public static void main(String[] args) {
        int[] numbers = { 10, 20, 30, 40, 50 };
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        double average = (double) sum / numbers.length;
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
    }

}
