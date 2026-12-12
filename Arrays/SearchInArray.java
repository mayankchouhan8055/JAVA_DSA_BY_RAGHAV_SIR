package Arrays;

public class SearchInArray{
    public static void LinearSearch(int[] arr , int target){
        boolean flag =  false; // element not in array = false 
        for(int i = 0 ; i<arr.length ; i++){
            if(arr[i]==target){
                System.out.println(arr[i] + " Found at Index :"+i);
                flag = true;
                break;
            }
        }
        if(!flag){
            System.out.println("Element Not Found in Array.");
        }
    }
    public static void main(String[] args) {
        int[] arr = {4,1,2,3,6,-1,8};
        LinearSearch(arr,11);
    }
}