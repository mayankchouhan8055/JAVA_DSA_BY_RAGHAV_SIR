package Pattern_Printing;

public class Pattern11 {
    public static void main(String[] args) {
        // 1234
        // 123
        // 12
        // 1

        int n = 5;

        for(int row=1 ; row<=n ; row++){
            for(int col=1 ; col<=(n-row+1) ; col++){
                System.out.print(col+" ");
            }
            System.out.println();
        }

        // abcd
        // abc
        // ab
        // a

        for(int row=1 ; row<=n ; row++){
            for(int col=1 ; col<=(n-row+1) ; col++){
                System.out.print((char)(col+96)+" ");
            }
            System.out.println();
        }
        
        // AAAA
        // BBB
        // CC
        // D
        for(int row=1 ; row<=n ; row++){
            for(int col=1 ; col<=(n-row+1) ; col++){
                System.out.print((char)(row+(int)'A'-1)+" ");
            }
            System.out.println();
        }
    }
}
