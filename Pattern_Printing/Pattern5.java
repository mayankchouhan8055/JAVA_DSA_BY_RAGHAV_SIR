package Pattern_Printing;

import java.util.Scanner;

public class Pattern5 {
    public static void main(String[] args) {
        //abcd
        //abcd
        //abcd
        //abcd

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                System.out.print((char)(col+96)+" ");
            }
            System.out.println();
        }
    }
}
