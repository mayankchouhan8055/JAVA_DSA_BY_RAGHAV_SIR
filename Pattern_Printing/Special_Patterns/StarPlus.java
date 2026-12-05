package Pattern_Printing.Special_Patterns;

import java.util.Scanner;

public class StarPlus {
    public static void main(String[] args) {
        // Condition n is odd
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                if(row == (n+1)/2 || col== (n+1)/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");

                }
            }
            System.out.println();
        }
    }
}
