public class JavaFunctionsExample3 {
    /*****************************************************************/
    // This file shows how function sequencing works
    // when functions call other functions
    /******************************************************************/
    public static void main(String[] args) {
        System.out.println("In main func");
        int x = 5;
        int y = 10;
        foo(x, y);
        System.out.println("Back in main func");
    }

    public static void foo(int x, int y) {
        System.out.println("In foo func");
        x++;
        foo2(y);
        System.out.println("Back in foo func");
    }

    public static void foo2(int y) {
        y++;
        System.out.println("In foo2 func");
    }

}
