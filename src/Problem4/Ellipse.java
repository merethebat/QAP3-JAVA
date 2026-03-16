package Problem4;

/**
 * Ellipse.java
 * Ellipse with major axis a and minor axis b.
 *
 * Constructor assigns the larger value to a and the smaller to b.
 *
 * Area = pi * a * b
 * Perimeter approximation:
 * P = pi * sqrt( 2(a^2 + b^2) - (a - b)^2 / 2 )
 */
public class Ellipse extends Shape {

    private double a; // major axis (largest)
    private double b; // minor axis (smallest)

    // constructor
    public Ellipse(String name, double axis1, double axis2) {
        super(name);

        // put the bigger one in a
        if (axis1 >= axis2) {
            this.a = axis1;
            this.b = axis2;
        } else {
            this.a = axis2;
            this.b = axis1;
        }
    }

    // getters
    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    // area of ellipse
    @Override
    public double area() {
        return Math.PI * a * b;
    }

    // perimeter approximation
    @Override
    public double perimeter() {
        double term1 = 2.0 * (a * a + b * b);
        double term2 = ((a - b) * (a - b)) / 2.0;
        return Math.PI * Math.sqrt(term1 - term2);
    }

    // scale the ellipse
    @Override
    public void scale(double factor) {
        a = a * factor;
        b = b * factor;

        // make sure a is still the larger axis
        if (b > a) {
            double temp = a;
            a = b;
            b = temp;
        }
    }
}