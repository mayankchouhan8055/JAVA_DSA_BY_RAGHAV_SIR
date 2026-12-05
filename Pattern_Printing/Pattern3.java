package Pattern_Printing;

import java.util.Scanner;

public class Pattern3 {
    public static void main(String[] args) {
        // 1234
        // 1234
        // 1234
        // 1234 
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }
}
