package divider;

public class Divider {

    public static double divide(double a, double b) {
        // Bei double liefert (a / 0.0) standardmässig Infinity statt einer Exception.
        if (b == 0.0) {
            throw new ArithmeticException("Division durch 0 ist nicht erlaubt.");
        }
        return a / b;
    }

    public static void main(String[] args) {
        try {
            System.out.println(divide(3, 0));
        } catch (ArithmeticException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
        System.out.println(divide(3, 2)); // 1.5
    }
}
