package Arrays;

public class Maximum {
    public static int Max(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max) max = arr[i];
        }
        return max;
    }
    public static int Max2(int[] arr){
        int max = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max) max = arr[i];
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,311,3,2,3};
        int max = Max(arr);
        System.out.println(max);
    }
}
