package Methods;

public class Syntax {
    public static void harsh(){
        ansh();
        System.out.println("Ashirwad");
    }

    public static void main(String[] args) {
        // The Main Method runs First - Always
        // We follow control of the program through main function
        harsh();
        System.out.println("Shravan");
    }

    public static void mayank(){
        System.out.println("Mayank");
    }

    public static void ansh(){
        mayank();
        System.out.println("Ansh");
    }
}
