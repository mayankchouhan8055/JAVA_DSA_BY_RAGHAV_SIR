package Arrays;

public class ArrayBasics {
    public static void main(String[] args) {
        int[] a = {6,19,7,69,9,171,5};
        // indexing
        System.out.println(a[5]);
        // updating element
        a[3] = 89;
        System.out.println(a[3]);

        // empty array creation
        int[] arr = new int[4]; // 4 size ka array , index 0 to 3
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        System.out.println(arr[0]);

    }
}
