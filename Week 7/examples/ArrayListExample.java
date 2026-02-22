package week_7;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        // Creating an ArrayList of Strings
        ArrayList<String> fruits = new ArrayList<>();

        // Adding elements to the ArrayList
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");

        // Accessing elements
        System.out.println("First fruit: " + fruits.get(0));

        // Modifying an element using set()
        fruits.set(1, "Blueberry"); // Replaces "Banana" with "Blueberry"

        // Displaying the updated list
        System.out.println("Updated fruits list:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // Removing an element
        fruits.remove("Cherry");

        // Checking the size before clearing
        System.out.println("Total fruits before clear: " + fruits.size());

        // Clearing the entire list
        fruits.clear();

        // Checking the size after clearing
        System.out.println("Total fruits after clear: " + fruits.size());
    }
}
