public class JavaArray {
    public static void main(String[] args) {
        int my_array[] = { 1, 2, 3, 4, 5 };

        add_(my_array);

        for (int i = 0; i < my_array.length; i++) {
            System.out.println(my_array[i]);
        }
    }

    public static void add_(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] += 10;
        }
    }
}
