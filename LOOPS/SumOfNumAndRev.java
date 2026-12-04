public class SumOfNumAndRev {
    public static void main(String[] args) {
        int n = 123;
        int r = 0;
        
        int i = n;
        while(i != 0){
            r *= 10;
            r += i%10;
            i /= 10;
        }

        System.out.println(n+r);
    }
}
