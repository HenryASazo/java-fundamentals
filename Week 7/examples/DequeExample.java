package week_7;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeExample {
    public static void main(String[] args) {
        // Create a Deque using ArrayDeque
        Deque<Integer> deque = new ArrayDeque<>();

        // Add elements to the front
        deque.addFirst(10);
        deque.addFirst(20);
        deque.addFirst(30);
        System.out.println("Deque after adding to the front: " + deque);

        // Add elements to the back
        deque.addLast(40);
        deque.addLast(50);
        System.out.println("Deque after adding to the back: " + deque);

        // Remove elements from the front
        int front = deque.removeFirst();
        System.out.println("Removed from front: " + front);
        System.out.println("Deque after removing from front: " + deque);

        // Remove elements from the back
        int back = deque.removeLast();
        System.out.println("Removed from back: " + back);
        System.out.println("Deque after removing from back: " + deque);

        // Peek elements without removing
        int peekFront = deque.peekFirst();
        int peekBack = deque.peekLast();
        System.out.println("First element: " + peekFront);
        System.out.println("Last element: " + peekBack);
    }
}
