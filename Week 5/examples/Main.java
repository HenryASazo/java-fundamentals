public class Main {
    public static void main(String[] args) {
        int[] arr = new int[5];
        double[] arr2 = new double[5];
        String[] arr3 = new String[5];
        boolean[] arr4 = new boolean[5];

        Integer var = new Integer(2); // Deprecated
        Integer var2 = Integer.valueOf(3);
        Double var3 = Double.valueOf(3.14);
        String name = new String("John"); // Deprecated

        System.gc();
        int x = 9;
        String name1 = "Henry";
        System.out.println(name1.toUpperCase());
        System.out.println();
    }
}
