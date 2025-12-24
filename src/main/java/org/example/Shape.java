package org.example;

import java.util.ArrayList;
import java.util.List;

public class Shape {
    private List<Point> points;

    public Shape() {
        points = new ArrayList<>();
    }

    public void addPoint(Point point) {
        points.add(point);
    }

    public double calculatePerimeter() {
        double perimeter = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            perimeter += current.distanceTo(next);
        }
        return perimeter;
    }

    public double getLongest() {
        double longest = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            double distance = current.distanceTo(next);
            if (distance > longest) {
                longest = distance;
            }
        }
        return longest;
    }

    public double getAverage() {
        double totalLength = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            totalLength += current.distanceTo(next);
        }
        return totalLength / points.size();
    }

    public void printPoints() {
        for (Point point : points) {
            System.out.println("Point: (" + point.getX() + ", " + point.getY() + ")");
        }
    }

    public List<Point> getPoints() {
        return points;
    }
}
