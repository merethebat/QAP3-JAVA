package Problem3;

/**
 * Circle.java
 * A circle is a special Ellipse where a = b = r.
 */
public class Circle extends Ellipse {

    // Constructor
    public Circle(String name, double radius) {
        super(name, radius, radius); // a and b are both the radius
    }

    // Getter for radius
    public double getRadius() {
        // for a circle, a == b == r
        return getA();
    }
}