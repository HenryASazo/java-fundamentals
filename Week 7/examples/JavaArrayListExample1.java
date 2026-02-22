package week_7;

import java.util.*;

public class JavaArrayListExample1 {
    /*
     * Write a method that takes an ArrayList<Integer> and returns a new reversed
     * list using a Deque (ArrayDeque). The method should use the deque’s ability to
     * insert at the front efficiently to reverse the order of elements.
     * 
     */
    public static ArrayList<Integer> reverseList(ArrayList<Integer> list) {
        Deque<Integer> deque = new ArrayDeque<>();
        System.out.println("Arraylist before adding to the front: " + list);
        // Push elements onto the deque
        for (int num : list) {
            deque.addFirst(num); // Push to front
        }
        System.out.println("Deque after pushing elements: " + deque);

        // Pop elements back into a list
        ArrayList<Integer> reversed = new ArrayList<>();
        while (!deque.isEmpty()) {
            reversed.add(deque.pop());
        }

        return reversed;
    }

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
        System.out.println(reverseList(numbers)); // Output: [50, 40, 30, 20, 10]
    }
}
/*
 * import java.util.*;
 * 
 * public class ReverseArrayList {
 * public static ArrayList<Integer> reverseList(ArrayList<Integer> list) {
 * ArrayList<Integer> reversed = new ArrayList<>();
 * 
 * // Add elements from the original list in reverse order
 * for (int i = list.size() - 1; i >= 0; i--) {
 * reversed.add(list.get(i));
 * }
 * 
 * return reversed;
 * }
 * 
 * public static void main(String[] args) {
 * ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, 30, 40,
 * 50));
 * System.out.println(reverseList(numbers)); // Output: [50, 40, 30, 20, 10]
 * }
 * }
 */