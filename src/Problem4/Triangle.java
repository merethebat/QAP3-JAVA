package Problem4;

/**
 * Triangle.java
 * Triangle with three sides. Checks triangle inequality in constructor.
 *
 * Perimeter = side1 + side2 + side3
 * Area uses Heron's formula:
 * s = (A + B + C) / 2
 * area = sqrt( s(s-A)(s-B)(s-C) )
 */
public class Triangle extends Shape {

    protected double side1;
    protected double side2;
    protected double side3;

    // constructor
    public Triangle(String name, double side1, double side2, double side3) {
        super(name);

        // sides must be positive
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            System.out.println("Error: triangle sides must be positive.");
            System.exit(1);
        }

        // triangle inequality check
        boolean ok = (side1 + side2 > side3) &&
                     (side2 + side3 > side1) &&
                     (side3 + side1 > side2);

        if (!ok) {
            System.out.println("Error: invalid triangle sides.");
            System.exit(1);
        }

        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    // perimeter
    @Override
    public double perimeter() {
        return side1 + side2 + side3;
    }

    // area using Heron's formula
    @Override
    public double area() {
        double s = perimeter() / 2.0;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    // scale triangle
    @Override
    public void scale(double factor) {
        if (factor <= 0) {
            System.out.println("Error: scale factor must be positive.");
            return;
        }

        side1 = side1 * factor;
        side2 = side2 * factor;
        side3 = side3 * factor;
    }
}