package Pattern_Printing;

import java.util.Scanner;

public class Pattern12 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();
        // HW
        // ****
        // -***
        // --**
        // ---*


        for (int row = 1; row <= n; row++) {
            for (int spc = 1; spc <= (row-1); spc++) {
                System.out.print("  ");
            }
            for (int str = 1; str <= (n-row+1); str++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
