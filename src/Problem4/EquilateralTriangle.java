package Problem4;

/**
 * EquilateralTriangle.java
 * Equilateral triangle: all three sides are equal.
 */
public class EquilateralTriangle extends Triangle {

    public EquilateralTriangle(String name, double side) {
        super(name, side, side, side);
    }

    @Override
    public void scale(double factor) {
        super.scale(factor);
    }
}