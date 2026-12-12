package Arrays;
import java.util.Arrays;

public class RotateArray {
     public static void reverseInRange(int[] arr , int i , int j){

        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        int r = 5;
        int n = arr.length;
        r = r %n ;

        // for(int i = 0 ; i<n-r; i++){
        //     int temp = arr[i];
        //     arr[i] = arr[i+r];
        //     arr[i+r] = temp;
        // }

        reverseInRange(arr,0,r-1);
        reverseInRange(arr,r,n-1);
        reverseInRange(arr,0,n-1);


        System.out.println(Arrays.toString(arr));
    }
}
