package Methods;

public class Builtin {
    public static void main(String[] args) {
        // Math. wale
        System.out.println(Math.sqrt(4));
        System.out.println(Math.cbrt(125));
        System.out.println(Math.abs(-125));
        System.out.println(Math.floor(-7.8)); // greatestIntFunction
        System.out.println(Math.min(5,9));
        System.out.println(Math.max(2.4,3.4));
        System.out.println(Math.pow(2,3));
        System.out.println(Math.pow(-3.14,-2.2)); // negative numbers having negative power becomes 'NaN'
        System.out.println(Math.pow(0,0)); // give 1

    }
}
