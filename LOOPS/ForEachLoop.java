public class ForEachLoop {
    // used to traverse datastructures
    public static void main(String[] args) {
        int[] arr = {5,2,3,4,2,2,32,2};
         for(int x : arr){ // for int x in(:) array 
            System.out.print(x+ " ");
        } 
        
        
         for(int x : arr){ // for int x in(:) array 
            x *= 2; // can't modify actual elements 
            System.out.println(x);
        }     

        
    }
}
