package Pattern_Printing.Special_Patterns;

import java.util.Scanner;

public class HollowRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();
        int m = sc.nextInt();
        

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= m; col++) {
                if (col == 1 || col == m || row ==1 || row==n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");

                }
            }
            System.out.println();
        }
    }
}
