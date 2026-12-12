package Arrays;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayListBasic {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(25);
        arr.add(21);
        arr.add(23);
        arr.add(36);

        // System.out.println(arr[2]); // can't print in ArrayList
        System.out.println(arr.get(2)); // we use this instead

        // arr[3] == 50 // can't do 
        arr.set(3,50); // we use this instead

        System.out.println(arr); // automatically applies internal loop to print the array beautifully
        int n = arr.size(); // analogous to arr.length
        for(int i = 0 ; i<n;i++){
            System.out.print(arr.get(i)+" ");
        }
        System.out.println();

        arr.add(1,100); // add element at particular index of array and shift rest elements
        System.out.println(arr);
        arr.remove(arr.size() - 1); // remove element from provided index
        System.out.println(arr);

        int i = 0 , j = arr.size() -1;
        while(i<j){
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--;
        }
        // Collections.reverse(arr); // reverses the array

        System.out.println(arr);


        // ArrayList of Other DataTypes
        ArrayList<Character> arr2 = new ArrayList<>();
        ArrayList<String> arr3 = new ArrayList<>();
    }
}
