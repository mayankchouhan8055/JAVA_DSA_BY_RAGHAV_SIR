package Arrays;
import java.util.Arrays;

public class DeepCopyShallowCopy {  
    public static void main(String[] args) {
        int[] arr = {10,20,30,40}; // contiguous memory allocation 
        int[] x = arr;
        x[0] = 100; // x is shallow copy of arr
        int[] deep = Arrays.copyOf(arr, arr.length ); // Deep Copy of Arr
        deep[0] = 200; // Doesn't Change arr , Separate copy , makes new array 
        System.out.println(x[0]); 
    }
}
