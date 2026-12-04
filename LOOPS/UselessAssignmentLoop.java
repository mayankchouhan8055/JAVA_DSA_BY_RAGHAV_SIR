public class UselessAssignmentLoop {
    public static void main(String[] args) {
        // Goes into Infinite loop
        for (int i = 1; i <= 10; i = i++) {
            System.out.println(i);
        }
    }
}
