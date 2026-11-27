package IF_ELSE;
import java.util.Scanner;

public class oddEven {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a Number :");
    int n = sc.nextInt();
    if(n%2==0) System.out.println("Even Number"); // if single line use like this
    else System.out.println("Odd Number"); // if multiple lines enclose in curly braces
  }  
}
