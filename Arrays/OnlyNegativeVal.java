package Arrays;

import java.util.Scanner;

public class OnlyNegativeVal {

    public static void Input(int[] arr) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Elements :");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }

    public static void Output(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<0) System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Elements :");
        int n = sc.nextInt();

        int[] arr = new int[n];
        Input(arr);
        Output(arr);

    }
}
