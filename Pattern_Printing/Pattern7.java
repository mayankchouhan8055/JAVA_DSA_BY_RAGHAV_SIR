package Pattern_Printing;

import java.util.Scanner;

public class Pattern7 {
    public static void main(String[] args) {
        // AAAA
        // BBBB
        // CCCC
        // DDDD



        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                System.out.print((char) (row + 64) + " ");
            }
            System.out.println();
        }

        // for small alphabets
        // for (int row = 1; row <= n; row++) {
        //     for (int col = 1; col <= n; col++) {
        //         System.out.print((char) (row + 96) + " ");
        //     }
        //     System.out.println();
        // }
    }
}
