package Problem2;
/**
 * Point.java
 * Represents a point (x, y) using float values.
 */
public class Point {

    // private instance variables
    private float x = 0.0f;
    private float y = 0.0f;

    // constructors
    public Point() {
        // default values already 0.0
    }

    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }

    // getters
    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    // setters
    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    // set both values
    public void setXY(float x, float y) {
        this.x = x;
        this.y = y;
    }

    // return x and y as an array
    public float[] getXY() {
        return new float[] {x, y};
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}