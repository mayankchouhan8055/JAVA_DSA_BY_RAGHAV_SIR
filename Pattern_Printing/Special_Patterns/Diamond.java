package Pattern_Printing.Special_Patterns;

import java.util.Scanner;

public class Diamond {
    public static void main(String[] args) {
        // ---*
        // --***
        // -*****
        // *******
        // -*****
        // --***
        // ---*

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        int nsp = n - 1;
        int nst = 1;

        for (int row = 1; row <= 2 * n - 1; row++) {
            for (int spc = 1; spc <= nsp; spc++) {
                System.out.print("  ");
            }
            for (int str = 1; str <= nst; str++) {
                System.out.print("* ");
            }
            if (row < n) {
                nsp--;
                nst += 2;
            } else {
                nsp++;
                nst -= 2;
            }
            System.out.println();
        }

    }
}
