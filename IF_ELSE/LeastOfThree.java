package IF_ELSE;

public class LeastOfThree {
    public static void main(String[] args) {
        int a = 1 , b = 2 , c = 3;
        
        if(a<=b){
            if(a<=c){
                System.out.println("a is smallest");
            }else{
                System.out.println("c is smallest");
            }
        }else{
            if(b<=c){
                System.out.println("b is smallest");
            }else{
                System.out.println("c is smallest");
            }
        }
    }
}
