public class JavaFunctionsExample2 {
    /*****************************************************************/
    // This file shows an example of Method Overloading
    // How functions can have the same name, so long as they
    // Have different signatures (paramters or return values)
    /******************************************************************/
    public static void main(String[] args) {
        int x = 5;
        double y = 5.0;
        char z = '5';
        foo(x);
        foo(y);
        foo(z);
    }

    public static void foo(double copy) {
        copy += 5;
        System.out.println(copy);
    }

    public static void foo(int copy) {
        copy += 5;
        System.out.println(copy);
    }

    public static void foo(char copy) {
        copy += 5;
        System.out.println(copy);
    }
}
