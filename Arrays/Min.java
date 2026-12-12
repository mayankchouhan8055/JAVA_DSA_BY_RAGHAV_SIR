package Arrays;

public class Min {
    public static void main(String[] args) {
        int[] arr = {3,7,3,-7,8};
        int min = Integer.MAX_VALUE;
        for(int i= 0 ; i<arr.length ; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println(min);
    }
}
