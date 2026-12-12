package Arrays;

public class Product {

    public static int Prodct(int[] arr) {
        int product = 1;
        for (int i = 0; i < arr.length; i++) {
            product *= arr[i];
        }
        return product;
    }

    public static void main(String[] args) {

        int[] arr = { -6, 8, 15, -2, 23, 47 };

        System.out.println(Prodct(arr));

    }
}
