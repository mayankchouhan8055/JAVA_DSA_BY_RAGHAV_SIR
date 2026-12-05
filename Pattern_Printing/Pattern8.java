package Pattern_Printing;

import java.util.Scanner;

public class Pattern8 {
    public static void main(String[] args) {
        // *
        // **
        // ***
        // ****

        

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }

        // Number Triangle
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
        // Alphabet Triangle 1
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print((char)(col+64) + " ");
            }
            System.out.println();
        }
        // Alphabet Triangle 2
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print((char)(row+64) + " ");
            }
            System.out.println();
        }
    }
}
