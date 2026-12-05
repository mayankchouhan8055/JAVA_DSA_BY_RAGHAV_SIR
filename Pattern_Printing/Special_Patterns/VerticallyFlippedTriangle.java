package Pattern_Printing.Special_Patterns;

import java.util.Scanner;

public class VerticallyFlippedTriangle {
    public static void main(String[] args) {
        //     *
        //    **
        //   ***
        //  ****
        // *****

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        // First Method
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                if (col >= (n - row + 1))
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }

        // Second Method
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                if (row + col > n)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }

        // Double Loop Method
        // separate loops for spc = space and str = star

        for (int row = 1; row <= n; row++) {
            for (int spc = 1; spc <= n - row; spc++) {
                System.out.print("  ");
            }

            for (int str = 1; str <= row; str++) {
                System.out.print("* ");
            }

            System.out.println();
        }


        // HW 
        //     1
        //    12
        //   123
        //  1234

        for (int row = 1; row <= n; row++) {
            for (int spc = 1; spc <= n - row; spc++) {
                System.out.print("  ");
            }

            for (int str = 1; str <= row; str++) {
                System.out.print(str+" ");
            }

            System.out.println();
        }

        // HW
        //    A
        //   BB
        //  CCC
        // DDDD

        for (int row = 1; row <= n; row++) {
            for (int spc = 1; spc <= n - row; spc++) {
                System.out.print("  ");
            }

            for (int str = 1; str <= row; str++) {
                System.out.print((char)(row+64)+" ");
            }

            System.out.println();
        }

    }
}
