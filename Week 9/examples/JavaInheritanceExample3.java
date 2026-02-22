// Java program demonstrating inheritance and method overriding
/* PROMPT
 * Problem: You are asked to create a simple Animal class and two subclasses: Dog and Cat
 * 
 * The Animal class should have a String variable name, which represents the
 * name of the animal.
 * 
 * The Animal class should have a constructor that takes a String parameter to
 * initialize the name field.
 * 
 * The Animal class should have a method makeSound() that prints
 * "Animal makes a sound".
 * 
 * The Dog class should inherit from Animal and override the makeSound() method
 * to print "Woof!".
 * 
 * The Cat class should inherit from Animal and override the makeSound() method
 * to print "Meow!".
 * 
 * In the Main class, create instances of Dog and Cat and call their makeSound()
 * methods.
 */
// Base class Animal
class Animal {
    String name;

    // Constructor of the Animal class
    Animal(String name) {
        this.name = name;
    }

    // Method to make a sound (to be overridden by subclasses)
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

// Subclass Dog
class Dog extends Animal {

    // Constructor of the Dog class that calls the parent class constructor
    Dog(String name) {
        super(name); // Call the parent class constructor to initialize the name
    }

    // Override makeSound method to provide Dog-specific behavior
    void makeSound() {
        System.out.println(name + " says Woof!");
    }
}

// Subclass Cat
class Cat extends Animal {

    // Constructor of the Cat class that calls the parent class constructor
    Cat(String name) {
        super(name); // Call the parent class constructor to initialize the name
    }

    // Override makeSound method to provide Cat-specific behavior
    @Override
    void makeSound() {
        System.out.println(name + " says Meow!");
    }
}

// Main class
public class JavaInheritanceExample3 {
    public static void main(String[] args) {
        // Create instances of Dog and Cat
        Dog myDog = new Dog("Buddy");
        Cat myCat = new Cat("Whiskers");

        // Call the makeSound method for each animal
        myDog.makeSound(); // Output: Buddy says Woof!
        myCat.makeSound(); // Output: Whiskers says Meow!
    }
}