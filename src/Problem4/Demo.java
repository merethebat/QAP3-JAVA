package Problem4;

/**
 * Demo.java
 * Makes shapes, prints them, scales them, then prints them again.
 *
 * Includes a static method that takes a Scalable array and
 * calls scale() on each object.
 */
public class Demo {

    // scale every object in the array
    public static void scaleAll(Scalable[] things, double factor) {
        for (int i = 0; i < things.length; i++) {
            things[i].scale(factor);
        }
    }

    public static void main(String[] args) {

        // create some shapes
        Shape[] shapes = new Shape[4];
        shapes[0] = new Circle("Circle 1", 3.0);
        shapes[1] = new Ellipse("Ellipse 1", 5.0, 2.0);
        shapes[2] = new Triangle("Triangle 1", 3.0, 4.0, 5.0);
        shapes[3] = new EquilateralTriangle("Eq Triangle 1", 6.0);

        System.out.println("Before scaling:");
        for (int i = 0; i < shapes.length; i++) {
            System.out.println(shapes[i]);
        }

        double factor = 2.0;

        // scale all shapes
        scaleAll(shapes, factor);   // works because Shape implements Scalable

        System.out.println();
        System.out.println("After scaling by " + factor + ":");

        for (int i = 0; i < shapes.length; i++) {
            System.out.println(shapes[i]);
        }
    }
}