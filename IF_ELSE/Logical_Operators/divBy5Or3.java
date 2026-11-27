package IF_ELSE.Logical_Operators;

public class divBy5Or3 {
    public static void main(String[] args) {
        int n = 7;
        if(n%3 ==0 || n%5 == 0){
            System.out.println("It is Divisible by 5 or 3");
        }else{
            System.out.println("It is not divisible by either");
        }
    }
}
