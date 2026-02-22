public class JavaInheritanceExample2 {

    static class Parent {
        public String name;

        Parent() {
            this.name = "Parent";
            System.out.println("Parent class constructor called with message: ");
        }

        String printName() {
            return name;
        }
    }

    static class Child extends Parent {
        Child() {
            this.name = "Child"; // Initialize the name field
            // super("Hello from Parent"); // Explicitly calling Parent's constructor
            System.out.println("Child class constructor called");
        }

        @Override
        String printName() {
            return name;
        }
    }

    public static void main(String[] args) {
        Child child = new Child(); // Calls Parent constructor with an argument
        System.out.println("This is the child name: " + child.printName());
    }

}
