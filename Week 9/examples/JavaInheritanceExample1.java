class JavaInheritanceExample1 {
    static class Parent {
        public String name;;

        void display() {
            System.out.println("This is the Parent class");
        }
    }

    static class Child extends Parent { // Child class inherits from Parent class
        void displayChild() {
            System.out.println("This is the Child class");
        }
    }

    public static void main(String[] args) {
        Child child = new Child(); // Creating an instance of the Child class
        child.display(); // Inherited from Parent class
        child.displayChild(); // Specific to Child class
    }
}
