package Arrays;
import java.util.Arrays;

public class SortArrayBuiltIn {
    public static void print(int[] arr ){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {4,1,2,3,6,-1,8};
        print(arr);
        Arrays.sort(arr); // BuiltIn Function To Sort Arrays
        print(arr);
    }
}
