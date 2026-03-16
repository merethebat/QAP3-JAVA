package Problem3;

/**
 * Shape.java
 * Abstract superclass for shapes. Each shape has a name, and can compute
 * its area and perimeter.
 */
public abstract class Shape {

    protected String name;

    // Constructor
    public Shape(String name) {
        this.name = name;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Abstract methods that subclasses must implement
    public abstract double area();
    public abstract double perimeter();

    /**
     * Only override toString in Shape (per instructions).
     * Subclasses do NOT override toString.
     */
    @Override
    public String toString() {
        return "Shape: " + name
                + ", area=" + area()
                + ", perimeter=" + perimeter();
    }
}