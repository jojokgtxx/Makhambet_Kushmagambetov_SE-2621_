package models;

import java.util.ArrayList;

public class Shape {
    private final ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        if (point == null) {
            throw new IllegalArgumentException("Point cannot be null");
        }

        points.add(point);
    }

    public double calculatePerimeter() {
        if (points.size() < 3) {
            return 0;
        }

        double sum = 0;

        for (int i = 0; i < points.size(); i++) {
            int next = (i + 1) % points.size();
            sum += points.get(i).distance(points.get(next));
        }

        return sum;
    }

    public double getAverageSide() {
        if (points.size() < 3) {
            return 0;
        }

        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        if (points.size() < 3) {
            return 0;
        }

        double max = 0;

        for (int i = 0; i < points.size(); i++) {
            int next = (i + 1) % points.size();
            double side = points.get(i).distance(points.get(next));

            if (side > max) {
                max = side;
            }
        }

        return max;
    }
}
