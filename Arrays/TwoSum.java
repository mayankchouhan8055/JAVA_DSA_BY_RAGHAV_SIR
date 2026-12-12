package Arrays;
import java.util.Arrays;

public class TwoSum {
    // return two elements from the array whose sum is equal the target
    public static int[] twoSum(int[] arr , int target){
        int[] ans = {-1,-1};
         for(int i=0 ; i<arr.length ; i++){
            for(int j = i+1 ; j<arr.length;j++){
                if(arr[i] + arr[j] == target){
                    ans[0] = i;
                    ans[1] = j;
                    break;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 5, 8, -3 };
        int target = 6;
        int[] ans = twoSum(arr, target);
        System.out.println(Arrays.toString(ans));

    }
}
