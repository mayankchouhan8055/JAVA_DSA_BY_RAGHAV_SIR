package IF_ELSE;

public class TeranaryGOT {
    public static void main(String[] args) {
        int a = 1000, b = 200, c = 2000;

        int ans = (a >= b) ? ((a >= c) ? a : c) : ((b >= c) ? b : c);
        System.out.println(ans);

    }
}
