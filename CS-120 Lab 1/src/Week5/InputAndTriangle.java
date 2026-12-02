import java.util.InputMismatchException;
import java.util.Scanner;
 
public class InputAndTriangle {
	static Scanner scan = new Scanner(System.in);
	public static void main(String[] args) {
		
		System.out.println("Enter a value");
		double valueOne = getInput();
		System.out.println("Enter a value");
		double valueTwo = getInput();
		System.out.println("Enter a value");
		double valueThree = getInput();
		
		System.out.println("Value One: " + valueOne + " Value Two: " + valueTwo + " Value Three: " + valueThree + "\n");
		
		System.out.println("Enter the base of triangle");
		double base = getInput();
		System.out.println("Enter the height of triangle");
		double height = getInput();
		System.out.println(triangleAread(base, height));
		
		
		System.out.println("Enter the first side of triangle");
		double sideOne = getInput();
		System.out.println("Enter the second side of triangle");
		double sideTwo = getInput();
		System.out.println("Enter the third side of triangle");
		double sideThree = getInput();
		System.out.println(trianglePerimeter(sideOne, sideTwo, sideThree));
		
		scan.close();
	}
	public static double getInput() {
		double valueDouble = 0;
		try {
			String value = scan.nextLine();
			if (value.isEmpty()) {
				throw new InputMismatchException();
			}
			valueDouble = Double.parseDouble(value);
			if (valueDouble <= 0) {
				throw new InputMismatchException();
			}
			System.out.println("user enter the value of: "+ valueDouble);
		} catch (InputMismatchException | NumberFormatException e) {
			// TODO: handle exception
			System.err.println("You need to enter positive value");
			System.exit(1);
		} 
		return valueDouble;
	}
	
	
	public static double triangleAread(double base, double height) {
		return base*height/2;
	}
	
	public static double trianglePerimeter(double sideOne, double sideTwo, double sideThree) {
		if ((sideOne + sideTwo) > sideThree &&  (sideOne + sideThree) > sideTwo  && (sideThree + sideTwo) > sideOne) {
			return sideOne + sideTwo + sideThree;
		}else {
			System.err.println("The inputs cannot form a triangle");
			System.exit(1);
		}
		return -1;
	}
	
	

}
