package Problem3;

/**
 * EquilateralTriangle.java
 * Equilateral triangle: all three sides are equal.
 */
public class EquilateralTriangle extends Triangle {

    // Constructor
    public EquilateralTriangle(String name, double side) {
        super(name, side, side, side); // all sides equal
    }

    // Getter for the side
    public double getSide() {
        return this.side1;
    }
}