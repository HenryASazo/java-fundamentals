package week_8;

public class LList {
    private Node head; // Head of the linked list
    /**************************************************************************
     * Prompt:
     * Create a Java program that implements a singly linked list with the
     * following features:
     * 
     * 1. Node Class – A private static inner class that represents each node in
     * the linked list, containing:
     * - An `int` data field.
     * - A `next` pointer to the next node.
     * 
     * 2. Linked List Operations:
     * - `append(int data)`: Adds a new node at the end of the list.
     * - `display()`: Prints the list in the format `data -> data -> null`, or
     * `"List is empty."` if the list is empty.
     * - `delete(int data)`: Removes a node containing the specified value; if the
     * value is not found, print `"Element not found."`.
     * - `contains(int data)`: Returns `true` if the value exists in the list,
     * otherwise `false`.
     * 
     * Ensure the class has a default constructor to initialize an empty list.
     *
     * Node class to represent each element in the linked list
     ****************************************************************************/
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    

    // Constructor to initialize the linked list
    public LList() {
        head = null;
    }

    // Method to add a new node at the end of the list
    public void append(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode; // If list is empty, new node is the head
        } else {
            Node current = head;
            // Traverse to the last node
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode; // Add new node at the end
        }
    }

    // Method to display the linked list
    public void display() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Method to delete a node with a specific value
    public void delete(int data) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        // If the head node itself contains the value to be deleted
        if (head.data == data) {
            head = head.next; // Move head to next node
            return;
        }

        // Traverse the list to find the node to be deleted
        Node current = head;
        while (current.next != null && current.next.data != data) {
            current = current.next;
        }

        // If the node to be deleted is found
        if (current.next != null) {
            current.next = current.next.next; // Remove the node
        } else {
            System.out.println("Element not found.");
        }
    }

    // Method to search for a value in the list
    public boolean contains(int data) {
        Node current = head;
        while (current != null) {
            if (current.data == data) {
                return true; // Element found
            }
            current = current.next;
        }
        return false; // Element not found
    }
}
