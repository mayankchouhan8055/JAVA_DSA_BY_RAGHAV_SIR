package IF_ELSE;

public class Rectangle {
    public static void main(String[] args) {
        
    int l = 2 , b = 2;

    double area = l * b;
    double peri = 2*(l+b);

    if(peri > area){
        System.out.println("Peri Greater than area");
    }else{
        System.out.println("Area greater than equal to peri");
    }
    }
}
