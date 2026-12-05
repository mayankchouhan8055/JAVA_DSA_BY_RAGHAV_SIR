package Pattern_Printing.Special_Patterns;

import java.util.Scanner;

public class CrossPattern {
    public static void main(String[] args) {

        // Condition n is odd
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                if (col == row || col == n - row + 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");

                }
            }
            System.out.println();
        }
    }
}
