package Problem3;

/**
 * Demo.java
 * Creates different shapes, stores them in a Shape array,
 * and prints name/area/perimeter via toString().
 */
public class Demo {

    public static void main(String[] args) {

        // create an array of shapes
        Shape[] shapes = new Shape[5];
        shapes[0] = new Circle("Circle 1", 3.0);
        shapes[1] = new Ellipse("Ellipse 1", 5.0, 2.0);
        shapes[2] = new Triangle("Triangle 1", 3.0, 4.0, 5.0);
        shapes[3] = new EquilateralTriangle("Eq Triangle 1", 6.0);
        shapes[4] = new Ellipse("Ellipse 2", 4.0, 4.0); // basically a circle but kept as ellipse

        // print all shapes
        for (int i = 0; i < shapes.length; i++) {
            System.out.println(shapes[i]); // toString() called automatically
            System.out.println(); // blank line for readability
        }
    }
}