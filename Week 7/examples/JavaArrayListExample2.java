package week_7;

import java.util.*;

public class JavaArrayListExample2 {
    /*
     * Write a method that takes an ArrayList<Integer>
     * and an integer k, and rotates
     * the list to the right by k positions.
     * If k is greater than the size of the
     * list, adjust it accordingly.
     * 
     * Example:
     * 
     * Input: [1, 2, 3, 4, 5], k = 2
     * Output: [4, 5, 1, 2, 3]
     */
    public static ArrayList<Integer> rotateRight(ArrayList<Integer> list, int k) {
        int size = list.size();
        k = k % size; // In case k > size

        for (int i = 0; i < k; i++) {
            list.add(0, list.remove(size - 1)); // Remove last and insert at front
        }

        return list;
    }

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        System.out.println(rotateRight(numbers, 2)); // Output: [4, 5, 1, 2, 3]
    }
}

/*
 * import java.util.*;
 * 
 * public class RotateWithDeque {
 * public static Deque<Integer> rotateRight(Deque<Integer> deque, int k) {
 * int size = deque.size();
 * k = k % size; // Reduce unnecessary rotations
 * 
 * for (int i = 0; i < k; i++) {
 * deque.addFirst(deque.removeLast()); // Move last element to the front
 * }
 * 
 * return deque;
 * }
 * 
 * public static void main(String[] args) {
 * Deque<Integer> numbers = new ArrayDeque<>(Arrays.asList(1, 2, 3, 4, 5));
 * System.out.println(rotateRight(numbers, 2)); // Output: [4, 5, 1, 2, 3]
 * }
 * }
 */