package Pattern_Printing;

public class Pattern1 {
    public static void main(String[] args) {
        // print n x m * pattern
        int n = 3;
        int m = 4;

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= m; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
