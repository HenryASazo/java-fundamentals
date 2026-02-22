package week_8;

public class Main {
    public static void main(String[] args) {
        LList list = new LList();

        // Append some elements to the list
        list.append(10);
        list.append(20);
        list.append(30);
        list.append(40);

        // Display the linked list
        System.out.println("Linked List:");
        list.display();

        // Delete an element
        System.out.println("Deleting 20 from the list:");
        list.delete(20);
        list.display();

        // Check if an element exists
        System.out.println("Does 30 exist in the list? " + list.contains(30));
        System.out.println("Does 50 exist in the list? " + list.contains(50));
    }
}
