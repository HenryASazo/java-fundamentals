/*
 * ✨ Practice Prompt: Inheritance in Java ✨
 *
 * 🏆 Problem Statement:
 * You are tasked with designing a simple Java application to represent different 
 * types of devices. You need to create a base class `Device` and two subclasses: 
 * `Laptop` and `Smartphone`.
 *
 * 📌 Requirements:
 * 1️⃣ The `Device` class should include:
 *    - A `String` variable `brand` (represents the brand name).
 *    - A `double` variable `price` (represents the price of the device).
 *    - A constructor that initializes these fields.
 *    - A method `displayDetails()` to print the brand and price.
 *    - A method `applyDiscount(double percentage)` to apply a discount to the price.
 *    - A method `powerOn()` to display a message that the device is turned on.
 *
 * 2️⃣ The `Laptop` class should inherit from `Device` and include:
 *    - An `int` variable `ramSize` (represents RAM size in GB).
 *    - A constructor that calls the `Device` constructor and initializes `ramSize`.
 *    - An overridden `displayDetails()` method that prints additional details.
 *    - A method `isGamingLaptop()` to check if the laptop is suitable for gaming.
 *
 * 3️⃣ The `Smartphone` class should inherit from `Device` and include:
 *    - A `boolean` variable `has5G` (indicates if the phone supports 5G).
 *    - A constructor that calls the `Device` constructor and initializes `has5G`.
 *    - An overridden `displayDetails()` method that prints additional details.
 *    - A method `checkNetworkCompatibility()` to determine if 5G is supported.
 *
 * 🖥️ Final Steps:
 * ✅ In the `Main` class:
 *    - Create instances of `Laptop` and `Smartphone` with appropriate values.
 *    - Display their details using `displayDetails()`.
 *    - Apply a discount using `applyDiscount()`.
 *    - Use `powerOn()` to turn on the devices.
 *    - Call their unique methods (`isGamingLaptop()`, `checkNetworkCompatibility()`).
 *
 * 🎯 Expected Outcome:
 * The program should correctly initialize and display details of both a laptop 
 * and a smartphone, apply discounts, and check their specific capabilities.
 */

// Base class: Device
class Device {
    String brand;
    double price;

    // Constructor
    Device(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    // Method to display device details
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Price: $" + price);
    }

    // Method to apply a discount
    void applyDiscount(double percentage) {
        price -= price * (percentage / 100);
        System.out.println("Discount applied! New Price: $" + price);
    }

    // Method to power on the device
    void powerOn() {
        System.out.println(brand + " device is now powered on.");
    }
}

// Subclass: Laptop
class Laptop extends Device {
    int ramSize; // RAM size in GB

    // Constructor
    Laptop(String brand, double price, int ramSize) {
        super(brand, price);
        this.ramSize = ramSize;
    }

    // Override displayDetails method to include RAM size
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("RAM Size: " + ramSize + "GB");
    }

    // Method to check if the laptop is suitable for gaming
    void isGamingLaptop() {
        if (ramSize >= 16) {
            System.out.println(brand + " laptop is suitable for gaming.");
        } else {
            System.out.println(brand + " laptop is not ideal for gaming.");
        }
    }
}

// Subclass: Smartphone
class Smartphone extends Device {
    boolean has5G; // Indicates if the phone supports 5G

    // Constructor
    Smartphone(String brand, double price, boolean has5G) {
        super(brand, price);
        this.has5G = has5G;
    }

    // Override displayDetails method to include 5G support
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Supports 5G: " + (has5G ? "Yes" : "No"));
    }

    // Method to check network compatibility
    void checkNetworkCompatibility() {
        if (has5G) {
            System.out.println(brand + " smartphone is compatible with 5G networks.");
        } else {
            System.out.println(brand + " smartphone supports only 4G networks.");
        }
    }
}

// Main class to test the implementation
public class JavaInheritanceExample4 {
    public static void main(String[] args) {
        // Create an instance of Laptop
        Laptop myLaptop = new Laptop("Dell", 1200.00, 16);
        System.out.println("Laptop Details:");
        myLaptop.displayDetails();
        myLaptop.applyDiscount(10);
        myLaptop.powerOn();
        myLaptop.isGamingLaptop();

        System.out.println(); // Line break for clarity

        // Create an instance of Smartphone
        Smartphone myPhone = new Smartphone("Samsung", 800.00, true);
        System.out.println("Smartphone Details:");
        myPhone.displayDetails();
        myPhone.applyDiscount(5);
        myPhone.powerOn();
        myPhone.checkNetworkCompatibility();
    }
}
