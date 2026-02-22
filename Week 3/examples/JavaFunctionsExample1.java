public class JavaFunctionsExample1 {
    /*****************************************************************/
    // This file shows an example of pass-by-value in Java
    /******************************************************************/
    public static void main(String[] args) {
        int x = 5;
        System.out.println(x); // 5
        foo(x);
        System.out.println(x); // 5
    }

    // Doesn't change the value of x
    public static void foo(int copy) {
        copy += 5;
    }
}
