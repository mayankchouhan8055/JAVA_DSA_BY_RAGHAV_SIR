public class TSAOfCuboid {
    public static void main(String[] args) {
        int l = 2;
        int b = 2;
        int h = 2;

        int tsa = 2 * (l*b + b*h + h*l);
        System.out.println("TSA of Cuboid :"+tsa);
    }
}
