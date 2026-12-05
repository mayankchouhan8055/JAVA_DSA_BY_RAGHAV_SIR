package Pattern_Printing.Special_Patterns;

import java.util.Scanner;

public class Pyramid {
    public static void main(String[] args) {
        // ---*
        // --***
        // -*****
        // *******
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int spc = 1; spc <= (n - row); spc++) {
                System.out.print("  ");
            }
            for (int str = 1; str <= (2 * row - 1); str++) {
                System.out.print("* ");
            }

            System.out.println();
        }
        
        // nsp nst Method
        // NSP = NUMBER OF SPACES
        // NST = NUMBER OF STARS
        int nsp = n-1;
        int nst = 1;
        for (int row = 1; row <= n; row++) {
            for (int spc = 1; spc <= nsp; spc++) {
                System.out.print("  ");
            }
            for (int str = 1; str <= nst; str++) {
                System.out.print("* ");
            }
            nsp--;
            nst+=2;
            System.out.println();
        }


    }
}
