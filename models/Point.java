package models;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        if (!Double.isFinite(x) || !Double.isFinite(y)) {
            throw new IllegalArgumentException("Invalid coordinates");
        }
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double distance(Point dest) {
        if (dest == null) {
            throw new IllegalArgumentException("Point cannot be null");
        }

        double dx = dest.x - x;
        double dy = dest.y - y;
        return Math.hypot(dx, dy);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
