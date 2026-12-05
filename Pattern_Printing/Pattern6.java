package Pattern_Printing;

import java.util.Scanner;

public class Pattern6 {
    public static void main(String[] args) {
        // 1111
        // 2222
        // 3333
        // 4444

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                System.out.print(row + " ");
            }
            System.out.println();
        }
    }
}
