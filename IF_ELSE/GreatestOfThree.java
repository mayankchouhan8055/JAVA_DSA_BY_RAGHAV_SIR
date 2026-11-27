package IF_ELSE;

public class GreatestOfThree {
    public static void main(String[] args) {
        
    int a = 100, b =100 , c =100;

    if(a>=b){
        if(a>=c){
            System.out.println("a is Greatest");
        }else{
            System.out.println("c is Greatest");
        }
    }else{
        if(b>=c){
            System.out.println("b is Greatest");
        }else{
            System.out.println("c is Greatest");
        }
    }
    }
}
