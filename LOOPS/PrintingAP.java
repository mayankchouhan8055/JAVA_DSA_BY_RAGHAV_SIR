public class PrintingAP {
    // AP: 2,5,8,11,14,17...
    public static void main(String[] args) {
        int n = 10;
        // for (int i = 2; i <= 3 * n - 1; i += 3) {
        //     System.out.print(i + " ");
        // }

        // Custom AP
        int a = 4, d = 6;
        for (int i = a; i <= n; i++) {
            System.out.print(a + " ");
            a += d;
        }

    }
}
