package Arrays;
import java.util.Arrays;
public class AddingOne {


public static int[] addingOne(int[] arr){

        int i = arr.length - 1;
        int carry = 1;
        while (i >= 0) {
            if (arr[i] + carry == 10) {
                arr[i] = 0;
                carry = 1;
            } else {
                arr[i] = arr[i] + carry;
                carry = 0;
            }

            i--;
        }

        if (carry != 0) {
            int[] newArr = new int[arr.length + 1];
            newArr[0] = 1;
            for (int itr = 0; itr < arr.length; itr++) {
                newArr[itr + 1] = arr[itr];
            }
            return newArr;
        } else
            return arr;
    }

    public static void main(String[] args) {
        int[] arr = { 8,9,9};
        int[] ans = addingOne(arr);

        System.out.println(Arrays.toString(ans));

    }
}
