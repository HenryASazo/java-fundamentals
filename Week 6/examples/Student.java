package week_6;

public class Student {
    // Attributes (Variables)
    // data members
    private String name;
    private int age;
    private double gpa;
    private boolean active;
    private String email;

    // default constructor
    Student() {
        this.name = "John Doe";
        this.age = 20;
        this.gpa = 4.0;
        this.active = true;
        this.email = "test1@gmail.com";
    }

    Student(String name, int age, double gpa, boolean isActive, String email) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
        this.active = isActive;
        this.email = email;
    }

    // Setter for GPA
    public void setGPA(double newGPA) {
        if (newGPA > 4.0 || newGPA < 0) {
            System.out.println("Invalid gpa amount");
            return;
        }
        this.gpa = newGPA;
    }

    // Getter for GPA
    public double getGPA() {
        return this.gpa;
    }
}