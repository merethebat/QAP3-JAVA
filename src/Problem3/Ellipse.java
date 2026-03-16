package Problem3;

/**
 * Ellipse.java
 * Ellipse with major axis a and minor axis b.
 * Constructor makes sure a is the larger value and b is the smaller.
 *
 * Area = pi * a * b
 * Perimeter uses the approximation formula:
 * P = pi * sqrt( 2(a^2 + b^2) - (a - b)^2 / 2 )
 */
public class Ellipse extends Shape {

    private double a; // major axis (largest)
    private double b; // minor axis (smallest)

    // Constructor
    public Ellipse(String name, double axis1, double axis2) {
        super(name);

        // assign a as the larger axis and b as the smaller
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

    // compute area
    @Override
    public double area() {
        return Math.PI * a * b;
    }

    // compute perimeter using approximation
    @Override
    public double perimeter() {
        double term1 = 2.0 * (a * a + b * b);
        double term2 = ((a - b) * (a - b)) / 2.0;
        return Math.PI * Math.sqrt(term1 - term2);
    }
}
