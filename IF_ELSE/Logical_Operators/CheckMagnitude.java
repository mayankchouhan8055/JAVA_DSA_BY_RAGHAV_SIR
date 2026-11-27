package IF_ELSE.Logical_Operators;

public class CheckMagnitude {
    public static void main(String[] args) {
    int n = -69;

    if(n<0){
        n = -n;
    }

    if(n < 69 ){
        System.out.println("Smaller than 69");
    } else{
        System.out.println("Greater than equal to 69");
    }
    }
}
