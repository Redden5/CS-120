package Week6;

public class Driver {

    public static void main(String[] args) {

        Rectangle rectangleOne = new Rectangle(4, 6);
        Rectangle r2 = new Rectangle();
        System.out.println(rectangleOne.getSideOne());
        System.out.println(rectangleOne.getSideTwo());
        System.out.println(rectangleOne.getArea());
        System.out.println(rectangleOne.getPerimeter());

        System.out.println(rectangleOne.name);


    }
}
