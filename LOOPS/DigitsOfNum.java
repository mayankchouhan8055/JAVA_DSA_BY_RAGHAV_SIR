public class DigitsOfNum {
    public static void main(String[] args) {
        int n = 543543;
        int count = 0;
        if(n==0) n = 1;

        while (n != 0) { // handles negative numbers better
            n = n / 10;
            count++;
        }

        System.out.println(count);
    }
}
