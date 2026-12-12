package Arrays;

public class Sum {
    public static int sum(int[] arr){
        int sum = 0;
        for(int i = 0 ; i<arr.length;i++){
            sum += arr[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        
        int[] arr = {-6,8,15,-2,23,47};

        System.out.println(sum(arr));

    }
}
