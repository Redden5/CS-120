package Week6;

public class Circle {
    private double radius;

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException();
        }
        this.radius = radius;
    }

    public double getArea(double radius) {
        return Math.PI * Math.pow(radius, 2);
    }

    public static double getPerimeter(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException();
        }
        return 0;
    }
}
