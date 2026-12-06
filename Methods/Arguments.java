package Methods;

public class Arguments {
    public static void max(int a, int b ,int c){ // the variables that receive those values(arguments) are parameters
        if(a>=b && a>=c) System.out.println("A is max");
        else if(b>=a && b>=c) System.out.println("B is max");
        else System.out.println("C is max");
    }
    public static void main(String[] args) {
        max(2,3,5); // the valus we pass in function are arguments
    }
}
