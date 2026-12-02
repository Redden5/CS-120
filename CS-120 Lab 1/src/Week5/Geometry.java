package Week5;

import java.util.Scanner;

/**
 * This program demonstrates different static methods
*/

public class Geometry
{
   public static void main(String[] args)
   { 
      int choice;       // The user's choice
      double value;     // The method's return value
      char letter;      // The user's Y or N decision
      double radius;    // The radius of the circle
      double length;    // The length of the rectangle
      double width;     // The width of the rectangle
      double height;    // The height of the triangle
      double base;      // The base of the triangle
      double side1;     // The first side of the triangle
      double side2;     // The second side of the triangle
      double side3;     // The third side of the triangle
      boolean inputFlag = true; //Flag for checking if input is valid

      // Create a scanner object to read from the keyboard
      Scanner keyboard = new Scanner(System.in);

      // The do loop allows the menu to be displayed first
      do
      {


         // TASK #1 Call the printMenu method
         printMenu();
         if (keyboard.hasNextInt()){
            choice = keyboard.nextInt();
         } else {
            choice = 9;
         }

            switch (choice) {
               case 1:
                  System.out.print("Enter the radius of " +
                          "the circle: ");
                  radius = keyboard.nextDouble();

                  // TASK #3 Call the circleArea method and
                  // store the result in the value variable
                  value = circleArea(radius);

                  System.out.println("The area of the " +
                          "circle is " + value);
                  break;
               case 2:
                  System.out.print("Enter the length of " +
                          "the rectangle: ");
                  length = keyboard.nextDouble();
                  System.out.print("Enter the width of " +
                          "the rectangle: ");
                  width = keyboard.nextDouble();

                  // TASK #3 Call the rectangleArea method and
                  // store the result in the value variable
                  value = rectangleArea(length, width);
                  System.out.println("The area of the " +
                          "rectangle is " + value);
                  break;
               case 3:
                  System.out.print("Enter the height of " +
                          "the triangle: ");
                  height = keyboard.nextDouble();
                  System.out.print("Enter the base of " +
                          "the triangle: ");
                  base = keyboard.nextDouble();

                  // TASK #3 Call the triangleArea method and
                  // store the result in the value variable
                  value = triangleArea(base, height);
                  System.out.println("The area of the " +
                          "triangle is " + value);
                  break;
               case 4:
                  System.out.print("Enter the radius of " +
                          "the circle: ");
                  radius = keyboard.nextDouble();

                  // TASK #3 Call the circumference method and
                  // store the result in the value variable
                  value = circleCircumference(radius);
                  System.out.println("The circumference " +
                          "of the circle is " +
                          value);
                  break;
               case 5:
                  System.out.print("Enter the length of " +
                          "the rectangle: ");
                  length = keyboard.nextDouble();
                  System.out.print("Enter the width of " +
                          "the rectangle: ");
                  width = keyboard.nextDouble();

                  // TASK #3 Call the perimeter method and
                  // store the result in the value variable
                  value = rectanglePerimeter(length, width);
                  System.out.println("The perimeter of " +
                          "the rectangle is " +
                          value);
                  break;
               case 6:
                  System.out.print("Enter the length of " +
                          "side 1 of the " +
                          "triangle: ");
                  side1 = keyboard.nextDouble();
                  System.out.print("Enter the length of " +
                          "side 2 of the " +
                          "triangle: ");
                  side2 = keyboard.nextDouble();
                  System.out.print("Enter the length of " +
                          "side 3 of the " +
                          "triangle: ");
                  side3 = keyboard.nextDouble();

                  // TASK #3 Call the perimeter method and
                  // store the result in the value variable
                  if (triangleCheck(side1, side2, side3)) {
                     value = trianglePerimeter(side1, side2, side3);
                     System.out.println("The perimeter of " +
                          "the triangle is " +
                          value);
                  } else {
                  System.out.println("Invalid lengths, triangle does not exist.");
               }
                  break;
               default:
                  System.out.println("You did not enter " +
                          "a valid choice.");
            }

         keyboard.nextLine(); // Consume the new line

         System.out.println("Do you want to exit " +
                            "the program (Y/N)?: ");
         String answer = keyboard.nextLine();
         letter = answer.charAt(0);

      } while(letter != 'Y' && letter != 'y');

      // Task 3 Extra: How you can be sure that user can enter double number but not String or Character?
      // Task 3 Extra: How you can be sure that the given side values for Triangle can form a Triangle?  Can sideOne = 1, sideTwo = 2, and sideThree = 3 be a Triangle?
   }

   // TASK #1 Create the printMenu method here

   /**
    * This method prints a menu of the methods this class includes,
    * prompting the user to select one.
    * @return : Returns a blank string as a place holder until it is assigned to a variable
    */
   private static String printMenu() {
      System.out.println("This is a geometry calculator" +
              "\nChoose what you would like to calculate" +
              "\n1. Find the are of a circle" +
              "\n2. Find the area of a rectangle" +
              "\n3. Find the area of a triangle" +
              "\n4. Find the circumference of a circle" +
              "\n5. Find the perimeter of a rectangle" +
              "\n6. Find the perimeter of a triangle" +
              "\nEnter the number of your choice: ");

      return "";
   }

   /**
    * This method check the length inputs from the user and makes sure that a triangle can exist with them.
    * @param side1 : First length
    * @param side2 : Second length
    * @param side3 : Third length
    * @return : Returns true if the triangle can exist and false if it does not.
    */
   private static boolean triangleCheck (double side1, double side2, double side3) {
      if ((side1 + side2) <= side3) {
         return false;
      } else if ((side1 + side3) <= side2) {
         return false;
      } else if ((side2 + side3) <= side1) {
         return false;
      }
      return true;
   }

   // TASK #2 Create the value-returning methods here

   /**
    * This method calculated the area of a circle with the given radius.
    * @param radius : This is the radius of the circle given from the user input.
    * @return : Returns the value of the area.
    */
   private static double circleArea(double radius) {
      return Math.PI * Math.pow(radius, 2);
   }

   /**
    * This method calculates the area of a rectangle with the given length and width.
    * @param length : Length of the rectangle from user
    * @param width : Width of the rectangle from user
    * @return : Returns the calculated area
    */
   private static double rectangleArea (double length, double width) {
      return (length * width);
   }

   /**
    * This method calculated the area of a triangle with the given base and height.
    * @param base : Base of the triangle given from the user
    * @param height : Height of the triangle given from the user
    * @return : Returns the calculated area
    */
   private static double triangleArea(double base, double height) {
      return ((0.5) * (base * height));
   }

   /**
    * This method calculates the circumference of a circle with a given radius from the user.
    * @param radius : Radius of the circle given from the user
    * @return : Returns the calculated circumference
    */
   private static double circleCircumference(double radius) {
      return (2 * (Math.PI * radius));
   }

   /**
    * This method calculates the perimeter of a rectangle with the given lengths and widths from the user.
    * @param length : Length of the rectangle given from the user
    * @param width : Width of the rectangle given from the user
    * @return : Returns the calculated perimeter
    */
   private static double rectanglePerimeter(double length, double width) {
      return ((2 * length) + (2 * width));
   }

   /**
    * This method calculates the perimeter of a triangle with the given side lengths from the user.
    * @param side1 : First length
    * @param side2 : Second length
    * @param side3 : Third length
    * @return Returns the calculated perimeter
    */
   private static double trianglePerimeter(double side1, double side2, double side3) {
      return (side1 + side2 + side3);
   }

   // TASK #4 Write javadoc comments for each method
}