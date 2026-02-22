/*
 * ✨ Practice Prompt: Vehicle Inheritance in Java ✨
 *
 * 🚗 Problem Statement:
 * You are tasked with designing a simple Java application to represent different 
 * types of vehicles. You need to create a base class `Vehicle` and two subclasses: 
 * `Car` and `Truck`.
 *
 * 📌 Requirements:
 * 1️⃣ The `Vehicle` class should include:
 *    - A `String` variable `brand` (represents the brand name).
 *    - An `int` variable `year` (represents the year of manufacture).
 *    - A constructor that initializes these fields.
 *    - A method `displayDetails()` to print vehicle details.
 *    - A method `honk()` that prints a generic honk sound.
 *
 * 2️⃣ The `Car` class should inherit from `Vehicle` and include:
 *    - A `boolean` variable `hasSunroof` (indicates if the car has a sunroof).
 *    - A constructor that calls the `Vehicle` constructor and initializes `hasSunroof`.
 *    - An overridden `displayDetails()` method to print additional details.
 *    - A method `openSunroof()` to simulate opening the sunroof.
 *    - An overridden `honk()` method with a car-specific honk.
 *
 * 3️⃣ The `Truck` class should inherit from `Vehicle` and include:
 *    - A `double` variable `cargoCapacity` (represents cargo capacity in tons).
 *    - A constructor that calls the `Vehicle` constructor and initializes `cargoCapacity`.
 *    - An overridden `displayDetails()` method to print additional details.
 *    - A method `loadCargo(double weight)` to simulate loading cargo.
 *    - An overridden `honk()` method with a truck-specific honk.
 *
 * 🛠️ Final Steps:
 * ✅ In the `Main` class:
 *    - Create instances of `Car` and `Truck` with appropriate values.
 *    - Display their details using `displayDetails()`.
 *    - Use `honk()` to simulate different horn sounds.
 *    - Call their unique methods (`openSunroof()`, `loadCargo()`).
 *
 * 🎯 Expected Outcome:
 * The program should correctly initialize and display details of both a car and a truck, 
 * use unique honking sounds, and demonstrate their specific capabilities.
 */

// Base class: Vehicle
class Vehicle {
    String brand;
    int year;

    // Constructor
    Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Method to display vehicle details
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }

    // Method to simulate honking
    void honk() {
        System.out.println(brand + " makes a generic honk!");
    }
}

// Subclass: Car
class Car extends Vehicle {
    boolean hasSunroof;

    // Constructor
    Car(String brand, int year, boolean hasSunroof) {
        super(brand, year);
        this.hasSunroof = hasSunroof;
    }

    // Override displayDetails method to include sunroof info
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Has Sunroof: " + (hasSunroof ? "Yes" : "No"));
    }

    // Method to simulate opening the sunroof
    void openSunroof() {
        if (hasSunroof) {
            System.out.println("Opening the sunroof of the " + brand + "!");
        } else {
            System.out.println("This " + brand + " doesn't have a sunroof.");
        }
    }

    // Override honk method with car-specific honk
    @Override
    void honk() {
        System.out.println(brand + " goes Beep Beep!");
    }
}

// Subclass: Truck
class Truck extends Vehicle {
    double cargoCapacity;

    // Constructor
    Truck(String brand, int year, double cargoCapacity) {
        super(brand, year);
        this.cargoCapacity = cargoCapacity;
    }

    // Override displayDetails method to include cargo capacity
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Cargo Capacity: " + cargoCapacity + " tons");
    }

    // Method to simulate loading cargo
    void loadCargo(double weight) {
        if (weight <= cargoCapacity) {
            System.out.println("Successfully loaded " + weight + " tons onto the " + brand + " truck.");
        } else {
            System.out.println("Cannot load " + weight + " tons! Max capacity is " + cargoCapacity + " tons.");
        }
    }

    // Override honk method with truck-specific honk
    @Override
    void honk() {
        System.out.println(brand + " goes Honk Honk!");
    }
}

// Main class to test the implementation
public class JavaInheritanceExample5 {
    public static void main(String[] args) {
        // Create an instance of Car
        Car myCar = new Car("Toyota", 2020, true);
        System.out.println("🚗 Car Details:");
        myCar.displayDetails();
        myCar.honk();
        myCar.openSunroof();

        System.out.println(); // Line break for clarity

        // Create an instance of Truck
        Truck myTruck = new Truck("Ford", 2018, 5.5);
        System.out.println("🚛 Truck Details:");
        myTruck.displayDetails();
        myTruck.honk();
        myTruck.loadCargo(4.0); // Load cargo within capacity
        myTruck.loadCargo(6.0); // Attempt to overload
    }
}
