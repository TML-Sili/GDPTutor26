package geometry;

public class Geometry {

    // Akzeptiert beliebige Objekte, die das Interface Circumference implementieren.
    public static void printCircumference(Circumference shape) {
        System.out.println(shape.circum());
    }

    public static void main(String[] args) {
        Square mySquare = new Square(2.0, 1.5);
        printCircumference(mySquare); // sollte "7.0" ausgeben
        Circle myCircle = new Circle(0.5);
        printCircumference(myCircle); // sollte etwa "3.14" ausgeben
    }
}
