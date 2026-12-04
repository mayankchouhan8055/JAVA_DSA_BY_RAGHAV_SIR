public class Factorial {
    public static void main(String[] args) {
        int n = 7;
        int fact = 1;
        
        // while(n != 0){
        //     fact *= n;
        //     n--;
        // }
        
        for(int i=1 ; i<= n ; i++){
            fact = fact * i;
        }

        System.out.println(fact);
    }
}
