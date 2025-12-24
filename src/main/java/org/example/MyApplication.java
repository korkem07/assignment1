package org.example;

import java.util.Random;

public class MyApplication {
    public static void main(String[] args) {

        Shape shape = new Shape();

        Random rand = new Random();

        for (int i = 0; i < 10; i++) {
            double x = rand.nextInt(101);
            double y = rand.nextInt(101);

            Point point = new Point(x, y);

            shape.addPoint(point);
        }

        System.out.println("Points in the shape:");
        shape.printPoints();

        Point firstPoint = shape.getPoints().get(0);
        Point lastPoint = shape.getPoints().get(shape.getPoints().size() - 1);
        System.out.println("\nDistance between first and last point: " + firstPoint.distanceTo(lastPoint));

        System.out.println("\nPerimeter: " + shape.calculatePerimeter());
        System.out.println("Longest side: " + shape.getLongest());
        System.out.println("Average side: " + shape.getAverage());
    }
}