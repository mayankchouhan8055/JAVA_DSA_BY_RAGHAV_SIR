package Pattern_Printing;

import java.util.Scanner;

public class Pattern4 {
    public static void main(String[] args) {
        // ABCD
        // ABCD
        // ABCD
        // ABCD

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                System.out.print((char) (col + 64) + " ");
            }
            System.out.println();
        }
    }
}
