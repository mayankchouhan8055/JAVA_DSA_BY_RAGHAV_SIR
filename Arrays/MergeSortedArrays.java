package Arrays;

import java.util.Arrays;

public class MergeSortedArrays {
    // merge two sorted arrays into one array
    public static void mergeArraysNormal(int[] arr1 , int[] arr2){


        int[] arr = new int[arr1.length + arr2.length];

        int i = 0;
        int j = 0;

        for(int k = 0 ; k<arr.length;k++){
            int ele1 = (i<arr1.length)? arr1[i] : Integer.MAX_VALUE;
            int ele2 = (j<arr2.length)? arr2[j] : Integer.MAX_VALUE;
            
            if(ele1 < ele2){
                arr[k] = ele1;
                i++;
            }else{
                arr[k] = ele2;
                j++;
            }
        }

        System.out.println(Arrays.toString(arr));
    }

    public static void mergeArraysFromBehind(int[] arr1 , int[] arr2){


        int[] arr = new int[arr1.length + arr2.length];

        int i = arr1.length-1;
        int j = arr2.length-1;

        for(int k = arr.length-1 ; k>=0;k--){
            int ele1 = (i>=0)? arr1[i] : Integer.MIN_VALUE;
            int ele2 = (j>=0)? arr2[j] : Integer.MIN_VALUE;
            
            if(ele1 > ele2){
                arr[k] = ele1;
                i--;
            }else{
                arr[k] = ele2;
                j--;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4};
        int[] arr2 = {5,6,9,11};
        mergeArraysNormal(arr1, arr2);
        mergeArraysFromBehind(arr1, arr2);

    }
}
