package Pattern_Printing;

import java.util.Scanner;

public class Pattern9 {
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                if(row%2!=0){
                    System.out.print(col+" ");
                }else{
                    System.out.print((char)(col+64)+" ");
                }
            }
            System.out.println();
        }
    }
}
