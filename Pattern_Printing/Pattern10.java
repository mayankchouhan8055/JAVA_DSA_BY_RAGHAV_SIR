package Pattern_Printing;

import java.util.Scanner;

public class Pattern10 {
    // horizontally flipped isosceles Triangle
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for(int row=1 ; row<=n ; row++){
            for(int col=1 ; col<=(n-row+1) ; col++){
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
