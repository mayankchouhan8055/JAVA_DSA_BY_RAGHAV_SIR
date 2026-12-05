package Pattern_Printing.Special_Patterns;

import java.util.Scanner;

public class BinaryTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                if((row+col)%2 == 0){
                    System.out.print(1);
                }else{
                    System.out.print(0);

                }
            }
            System.out.println();
        }
    }
}
