package Problem4;

/**
 * Circle.java
 * A circle is a special ellipse where a = b = radius.
 */
public class Circle extends Ellipse {

    // constructor
    public Circle(String name, double radius) {
        super(name, radius, radius);
    }

    // return the radius of the circle
    public double getRadius() {
        // since for a circle a == b
        return getA();
    }

    /**
     * scale the circle by a factor
     * Ellipse.scale() already scales both axes equally,
     * so we just call the parent method.
     */
    @Override
    public void scale(double factor) {
        super.scale(factor);
    }
}