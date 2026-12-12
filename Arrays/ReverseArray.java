package Arrays;

public class ReverseArray {

    public static void reverseInRange(int[] arr , int st , int end){

        int i = st;
        int j = end;

        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
    
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,2,2,4};

        int i = 0;
        int j = arr.length-1;

        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        for(int ele : arr) System.out.print(ele+" ");
    }
}
