import java.util.Scanner;

public class Factors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n = sc.nextInt();

        for(int i = 1 ; i < Math.sqrt(i) ; i++){
            if(n%i==0){
                System.out.println(i);
                if(i*i!=n) System.out.println(n/i);
            }
        }
        
    }
}
