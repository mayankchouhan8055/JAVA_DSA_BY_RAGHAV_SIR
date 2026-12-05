package Pattern_Printing.Special_Patterns;

import java.util.Scanner;

public class Bridge {
    public static void main(String[] args) {
        // *********
        // ****-****
        // ***---***
        // **-----**
        // *-------*

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int str = 1; str <= 2*n-1; str++) {
            System.out.print("* ");
        }
        System.out.println();

        int nsp = 1;
        int nst = n-1;
        for (int row = 1; row <= n-1; row++) {
            for (int str = 1; str <= nst; str++) {
                System.out.print("* ");
            }
            for (int spc = 1; spc <= nsp; spc++) {
                System.out.print("  ");
            }
            for (int str = 1; str <= nst; str++) {
                System.out.print("* ");
            }

            nsp = 2 * row + 1;
            nst--;

            System.out.println();
        }
    }
}
