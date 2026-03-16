package Problem2;
/**
 * Demo.java
 * Runs a quick test of Point and MovablePoint.
 */
public class Demo {

    public static void main(String[] args) {

        Point p1 = new Point();
        System.out.println("p1 = " + p1);

        Point p2 = new Point(2.5f, 3.0f);
        System.out.println("p2 = " + p2);

        p2.setXY(7.0f, -1.5f);
        float[] xy = p2.getXY();
        System.out.println("p2 after setXY = " + p2 + " getXY = [" + xy[0] + ", " + xy[1] + "]");

        System.out.println();

        MovablePoint mp1 = new MovablePoint(1.0f, 1.0f, 0.5f, -0.25f);
        System.out.println("mp1 = " + mp1);

        mp1.move();
        System.out.println("mp1 after 1 move = " + mp1);

        mp1.move().move();
        System.out.println("mp1 after 3 moves total = " + mp1);

        System.out.println();

        MovablePoint mp2 = new MovablePoint(2.0f, 3.0f);
        System.out.println("mp2 = " + mp2);
    }
}