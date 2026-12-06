package Methods;

public class Swap {
    public static void swap(int a, int b) {
        // can'te do inside a function as
        // pass by reference not available in java
    }

    public static void main(String[] args) {
        int a = 12, b = 13;
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // swapping
        int temp = a;
        a = b;
        b = temp;

        // second method
        a = a + b;
        b = a - b;
        a = a - b;


        // double swapping == no change
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
