package IF_ELSE;

public class CustomOutput {
    public static void main(String[] args) {
    int n = 17;

    if(n%5==0 && n%3==0){
        System.out.println("Apurva");
    }else if(n%5==0){
        System.out.println("Riya");
    }else if(n%3 == 0){
        System.out.println("Banu");
    }else{
        System.out.println("Isha");
    }
    }
}
