public class Power {
    public static void main(String[] args) {
        int a = 2;
        int b = 4;
        int pow = 1;

        for(int i=1 ; i<= 4 ; i++){
            pow *= a;
        }

        System.out.println(a+" raised to the power "+b+" is equal to "+ pow);
    }
}
