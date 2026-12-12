package Arrays;

import java.util.Scanner;

public class ArrayInputOutput {
    public static void Input(int[] arr){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Elements one by one :");
        for(int i=0;i<arr.length ; i++){
            arr[i] = sc.nextInt();
        }
        
    }
    public static void Output(int[] arr){
        for(int i=0;i<arr.length ; i++){
        System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = new int[10];
        Input(arr);
        Output(arr);
        
    }
}
