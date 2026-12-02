package Week2;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 * This code shows how to use the different variable types in java.
 */

public class NumericTypes
{
   public static void main (String [] args)
   {
      Scanner keyboard = new Scanner(System.in);
      // TASK #2 Create a Scanner object here
      // (not used for alternate)
      // Identifier declarations
      final double NUMBER = 2 ;        // Number of scores
      final double SCORE1 = 100;       // First test score
      final double SCORE2 = 95;        // Second test score
      final int BOILING_IN_F = 212; // Boiling temperature
      int fToC;                     // Temperature Celsius
      double average;               // Arithmetic average
      String output;                // Line of output

      // TASK #2 declare variables used here
      // TASK #3 declare variables used here
      // TASK #4 declare variables used here

      // Find an arithmetic average.
      average = (SCORE1 + SCORE2) / NUMBER;
      output = SCORE1 + " and " + SCORE2 +
               " have an average of " + average;
      System.out.println(output);

      // Convert Fahrenheit temperature to Celsius.
      fToC = (BOILING_IN_F - 32) * 5/9;
      output = BOILING_IN_F + " in Fahrenheit is " +
               fToC + " in Celsius.";
      System.out.println(output);
      System.out.println();// To leave a blank line

      //TASK #2

      // Prompt the user for first name
      // Read the user's first name
   String firstName = JOptionPane.showInputDialog(null, "Enter first name", "First Name", JOptionPane.QUESTION_MESSAGE);

      // Prompt the user for last name
      // Read the user's last name
   String lastName = JOptionPane.showInputDialog(null, "Enter last name.", "Last Name", JOptionPane.QUESTION_MESSAGE);
      // Concatenate the user's first and last names
   String fullName = firstName + " " + lastName;
      // Print out the user's full name
   JOptionPane.showMessageDialog(null, "Your full name is " + fullName, "User's full name.", JOptionPane.INFORMATION_MESSAGE);

   System.out.println();// To leave a blank line

      // ADD LINES FOR TASK #3 HERE
      // Get the first character from the user's first name
      String firstInitial = String.valueOf(firstName.charAt(0));
      // Print out the user's first initial
      System.out.println(firstInitial);
      // Convert the user's full name to uppercase
      fullName = fullName.toUpperCase();
      // Print out the user's full name in uppercase
      System.out.println(fullName);
      System.out.println();      // To leave a blank line

      // ADD LINES FOR TASK #4 HERE
      // Prompt the user for a diameter of a sphere
      System.out.println("Enter the diameter.");
      // Read the diameter
      double diameter = keyboard.nextDouble();
      // Calculate the radius
      double radius = diameter / 2;
      // Calculate the volume
      double volume = (4.0/3.0) * Math.PI * Math.pow(radius, 3);
      // Print out the volume
      System.out.println(volume);
   }
}