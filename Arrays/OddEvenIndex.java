package Arrays;

public class OddEvenIndex {
    // Multiply odd index element with 2 and add 10 to even index elements

    public static void print(int[] arr ){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        
        int[] arr = {4,1,2,3,6,-1,8};

        print(arr);

        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                arr[i] += 10;
            }else{
                arr[i] *= 2;
            }
        }

        print(arr);
    }
}
