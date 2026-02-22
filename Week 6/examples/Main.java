package week_6;

public class Main {
    public static void main(String[] args) {
        System.out.println("This is the Main class!");

        // Creating a student object
        Student student1 = new Student();
        Student student2 = new Student("Henry Sazo", 23, 2.7, false, "example@gmail.com");

        student2.setGPA(4.5);
        System.out.println(student1.getGPA());
    }
}
