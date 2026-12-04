import java.util.Scanner;

public class CompositeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int n = sc.nextInt();

        if(n==1) System.out.println("Neither Prime nor Composite");

        boolean flag = true;

        for(int i=2 ; i<Math.sqrt(n) ;  i++){
            if(n%i==0){
                flag = false;
                break;
            }
        }

        if(flag) System.out.println("Prime Number");
        else System.out.println("Composite Number");
    }
}
