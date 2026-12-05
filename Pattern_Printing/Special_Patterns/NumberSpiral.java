package Pattern_Printing.Special_Patterns;

public class NumberSpiral {
    public static void main(String[] args) {
        // 111
        // 121
        // 111

        int n = 5;

        for (int row = 1; row <= 2 * n - 1; row++) {
            for (int col = 1; col <= 2*n -1; col++) {
                int a = row, b = col;
                if(a>n) a = 2 * n - row; // I learned am amazing concept here
                if(b>n) a = 2 * n - col;
                System.out.print((a<b)? a : b);
            }
            System.out.println();
        }
    }
}
