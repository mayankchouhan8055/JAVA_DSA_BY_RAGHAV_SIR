package Pattern_Printing.Special_Patterns;

import java.util.Scanner;

public class Rhombus {
    public static void main(String[] args) {
        // ---****
        // --****
        // -****
        // ****

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int spc = 1; spc <= (n - row); spc++) {
                System.out.print("  ");
            }
            for (int str = 1; str <= n; str++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
