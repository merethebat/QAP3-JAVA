package Problem4;

/**
 * Shape.java
 * Abstract superclass for shapes. Now implements Scalable.
 *
 * Each shape has a name and can compute its area and perimeter.
 * Shape is abstract, so subclasses will implement scale().
 */
public abstract class Shape implements Scalable {

    protected String name;

    // constructor
    public Shape(String name) {
        this.name = name;
    }

    // getter
    public String getName() {
        return name;
    }

    // subclasses must implement these
    public abstract double area();
    public abstract double perimeter();

    // toString method used by all shapes
    @Override
    public String toString() {
        return "Shape: " + name
                + ", area=" + area()
                + ", perimeter=" + perimeter();
    }
}
