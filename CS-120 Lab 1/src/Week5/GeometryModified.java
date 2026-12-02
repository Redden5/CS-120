import java.util.InputMismatchException;
import java.util.Scanner;

/**
   This program demonstrates static methods
 */

public class GeometryModified
{
	// Create a scanner object to read from the keyboard
	static Scanner keyboard = new Scanner(System.in);
	public static void main(String[] args)
	{ 
		int choice;       // The user's choice
		double value = 0; // The method's return value
		char letter;      // The user's Y or N decision
		double radius;    // The radius of the circle
		double length;    // The length of the rectangle
		double width;     // The width of the rectangle
		double height;    // The height of the triangle
		double base;      // The base of the triangle
		double side1;     // The first side of the triangle
		double side2;     // The second side of the triangle
		double side3;     // The third side of the triangle



		// The do loop allows the menu to be displayed first
		do
		{
			// TASK #1 Call the printMenu method

			choice = (int) getInput();

			switch(choice)
			{
			case 1:
				System.out.print("Enter the radius of " +
						"the circle: ");
				radius = getInput();

				// TASK #3 Call the circleArea method and
				// store the result in the value variable

				System.out.println("The area of the " +
						"circle is " + value);
				break;
			case 2:
				System.out.print("Enter the length of " +
						"the rectangle: ");
				length = getInput();
				System.out.print("Enter the width of " +
						"the rectangle: ");
				width = getInput();

				// TASK #3 Call the rectangleArea method and
				// store the result in the value variable

				System.out.println("The area of the " +
						"rectangle is " + value);
				break;
			case 3:
				System.out.print("Enter the height of " +
						"the triangle: ");
				height = getInput();
				System.out.print("Enter the base of " +
						"the triangle: ");
				base = getInput();

				// TASK #3 Call the triangleArea method and
				// store the result in the value variable

				System.out.println("The area of the " +
						"triangle is " + value);
				break;
			case 4:
				System.out.print("Enter the radius of " +
						"the circle: ");
				radius = getInput();

				// TASK #3 Call the circumference method and
				// store the result in the value variable

				System.out.println("The circumference " +
						"of the circle is " +
						value);
				break;
			case 5:
				System.out.print("Enter the length of " +
						"the rectangle: ");
				length = getInput();
				System.out.print("Enter the width of " +
						"the rectangle: ");
				width = getInput();

				// TASK #3 Call the perimeter method and
				// store the result in the value variable

				System.out.println("The perimeter of " +
						"the rectangle is " +
						value);
				break;
			case 6:
				System.out.print("Enter the length of " +
						"side 1 of the " +
						"triangle: ");
				side1 = getInput();
				System.out.print("Enter the length of " +
						"side 2 of the " +
						"triangle: ");
				side2 = getInput();
				System.out.print("Enter the length of " +
						"side 3 of the " +
						"triangle: ");
				side3 = getInput();

				// TASK #3 Call the perimeter method and
				// store the result in the value variable

				System.out.println("The perimeter of " +
						"the triangle is " +
						value);
				break;
			default:
				System.out.println("You did not enter " +
						"a valid choice.");
			}
			//keyboard.nextLine(); // Consume the new line

			System.out.println("Do you want to exit " +
					"the program (Y/N)?: ");
			String answer = keyboard.nextLine();
			if (answer.isEmpty()) {
				System.out.println("No Y or N, exiting....");
				break;
			}
			letter = answer.charAt(0);

		} while(letter != 'Y' && letter != 'y');


		keyboard.close();
	}

	// TASK #1 Create the printMenu method here
	// TASK #2 Create the value-returning methods here
	// TASK #4 Write javadoc comments for each method



	public static double getInput() {
		double valueDouble = 0;
		try {
			String value = keyboard.nextLine();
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
}
