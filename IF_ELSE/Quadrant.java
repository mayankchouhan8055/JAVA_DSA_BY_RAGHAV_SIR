package IF_ELSE;

public class Quadrant {
    public static void main(String[] args) {
        int x = 0 , y = 0;

        if(x>0 && y>0){
            System.out.println("First Quadrant");
        }else if(x<0 && y<0){
            System.out.println("Third Quadrant");
        }else if(x<0 && y>0){
            System.out.println("Second Quadrant");
        }else if(x>0 && y<0){
            System.out.println("Fourth Quadrant");
        }else{
            System.out.println("Origin");
        }
    }
}
