package IF_ELSE;

import java.util.Scanner;

public class AbsoluteVal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number :");
        int n = sc.nextInt();
        if(n < 0)  n *= -1;
        System.out.println(n);
    }
}
