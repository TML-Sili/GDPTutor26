package geometry;

public class Square implements Circumference {
    private final double a;
    private final double b;

    public Square(double a, double b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public double circum() {
        return 2.0 * (a + b);
    }
}
