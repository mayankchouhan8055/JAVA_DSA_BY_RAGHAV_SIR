public class GP {
    public static void main(String[] args) {
        // gp : 1,2,4,8 .. n terms 
        int n = 5; 
        int a = 1 , r = 2;
        for(int i = 1 ; i <= n ; i++){
            System.out.print(a+" ");
            a = a*r;
        }
    }
}
