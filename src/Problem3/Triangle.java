package Problem3;

/**
 * Triangle.java
 * Triangle with three sides. Checks the triangle inequality rule in constructor.
 *
 * Perimeter = side1 + side2 + side3
 * Area uses Heron's formula:
 * s = (side1 + side2 + side3) / 2
 * area = sqrt( s * (s-side1) * (s-side2) * (s-side3) )
 */
public class Triangle extends Shape {

    protected double side1;
    protected double side2;
    protected double side3;

    // Constructor
    public Triangle(String name, double side1, double side2, double side3) {
        super(name);

        // check positive sides
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            System.out.println("Error: triangle sides must be positive.");
            System.exit(1);
        }

        // triangle inequality check
        boolean ok = (side1 + side2 > side3) &&
                     (side2 + side3 > side1) &&
                     (side3 + side1 > side2);

        if (!ok) {
            System.out.println("Error: invalid triangle sides. Triangle inequality not satisfied.");
            System.exit(1);
        }

        // assign sides
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    // getters
    public double getSide1() {
        return side1;
    }

    public double getSide2() {
        return side2;
    }

    public double getSide3() {
        return side3;
    }

    // compute perimeter
    @Override
    public double perimeter() {
        return side1 + side2 + side3;
    }

    // compute area using Heron's formula
    @Override
    public double area() {
        double s = perimeter() / 2.0;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
}
