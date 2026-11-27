package IF_ELSE;

import java.util.Scanner;

public class IntOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a real number :");
        double n = sc.nextDouble();

        if(n>(int)n){
            System.out.println("Not Integer");
        }else{
            System.out.println("Integer");
        }
        
        
    }
}
