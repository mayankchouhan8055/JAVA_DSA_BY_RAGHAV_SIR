package IF_ELSE;
import java.util.Scanner;

public class DivBy5 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a Number :");
    int n = sc.nextInt();
    if(n%5==0) System.out.println("Divisible by Number 5"); // if single line use like this
    else System.out.println("Not divisible by Number 5"); // if multiple lines enclose in curly braces
  }  
}
