import java.util.Scanner;

public class Yashika {
    public static void main(String[] args) {
        // Print yashika n number of times
        System.out.print("Enter a Number (N)");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1 ; i <= n ; i++){
            System.out.println("Yashika");
        }
        sc.close();
    }
}
