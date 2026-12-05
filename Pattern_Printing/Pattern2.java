package Pattern_Printing;

import java.util.Scanner;

public class Pattern2 {
    public static void main(String[] args) {
        // print n x n star pattern
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
