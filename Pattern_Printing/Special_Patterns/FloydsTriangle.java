package Pattern_Printing.Special_Patterns;

import java.util.Scanner;

public class FloydsTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();
        int itr = 1;

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
              System.out.print(itr+" ");
              itr++;  
            }
            System.out.println();
        }

        // SECOND METHOD CURRENTLY IN WORK
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
              System.out.print(((row*2)+col-1)+" ");
            }
            System.out.println();
        }
    }
}
