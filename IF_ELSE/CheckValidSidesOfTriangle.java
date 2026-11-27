package IF_ELSE;

public class CheckValidSidesOfTriangle {
    public static void main(String[] args) {
        int a = 5 , b = 3 , c = 5 ;

        if(a+b>c && b+c >a && c + a > b){
            System.out.println("Valid Triangle");    
        }else{
            System.out.println("Invalid Triangle");
        }
    }
}
