package geometry;

public class Circle implements Circumference {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double circum() {
        return 2.0 * Math.PI * radius;
    }
}
