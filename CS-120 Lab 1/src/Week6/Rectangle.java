package Week6;

public class Rectangle {

    public static String name = "Rectangle";
    private int sideOne;
    public int sideTwo;

    public Rectangle() {
        sideOne = 0;
        sideTwo = 0;
    }
    public Rectangle(int sideOne, int sideTwo) {
        this.sideOne = sideOne;
        this.sideTwo = sideTwo;
    }

    public int getSideOne() {
        return sideOne;
    }

    public void setSideOne(int sideOne) {
        if (sideOne < 0) {
            throw new IllegalArgumentException();
        }
        this.sideOne = sideOne;
    }

    public int getSideTwo() {
        return sideTwo;
    }

    public void setSideTwo(int sideTwo) {
        if (sideTwo < 0) {
            throw new IllegalArgumentException();
        }
        this.sideTwo = sideTwo;
    }

    public double getArea() {
        if (sideOne < 0 || sideTwo < 0) {
            throw new IllegalArgumentException();
        }
        return sideOne * sideTwo;
    }

    public double getPerimeter() {
        if (sideOne < 0 || sideTwo < 0) {
            throw new IllegalArgumentException();
        }
        return 2 * (sideOne + sideTwo);
    }
}
