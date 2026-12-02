package Week12;

import java.util.Scanner;

/**
   This program calculates the geometric and
   harmonic progression for a number entered
   by the user.
*/

public class Progression {
   public static void main(String[] args) {
      Scanner keyboard = new Scanner (System.in);

      System.out.println("This program will calculate " +
                         "the geometric and harmonic " +
                         "progression for the number " +
                         "you enter.");
                         
      System.out.print("Enter an integer that is " +
                       "greater than or equal to 1: ");
                       
      int input = keyboard.nextInt();

      // Match the method calls with the methods you write
      int geomAnswer;
      double harmAnswer;

      System.out.println("Using recursion: ");
      try {
         geomAnswer = geometricRecursive(input);
         System.out.println("The geometric progression of " +
                 input + " is " + geomAnswer);

         harmAnswer = harmonicRecursive(input);
         System.out.println("The harmonic progression of " +
                 input + " is " + harmAnswer);

      } catch (IllegalArgumentException e) {
         System.out.println("Invalid Input.");
      }

      System.out.println();

      // Match the method calls with the methods you write
      System.out.println("Using iteration:");
      try {
         geomAnswer = geometricIterative(input);
         System.out.println("The geometric progression of " +
                 input + " is " + geomAnswer);

         harmAnswer = harmonicIterative(input);
         System.out.println("The harmonic progression of " +
                 input + " is " + harmAnswer);

      } catch (IllegalArgumentException e) {
         System.out.println("Invalid Input.");
      }

   }

   // ADD LINES FOR TASK #2 HERE

   // Write the geometricRecursive method
   public static int geometricRecursive(int n) {
       if (n < 1) {
          throw new IllegalArgumentException();
       }
       if (n == 1) {
          return 1;
       }
       return (n * (geometricRecursive(n - 1)));
   }


   // Write the geometricIterative method
   public static int geometricIterative(int n) {
      int temp = 1;
      int total = 1;

      if (n < 1) {
         throw new IllegalArgumentException();
      } else if (n == 1){
         return 1;
      } else {
         for (int i = n; i > 0; i--) {
            total = total * i;
         }
      }
      return total;
   }

   // Write the harmonicRecursive method
   public static double harmonicRecursive(int n) {
      if (n < 1.0) {
         throw new IllegalArgumentException();
      }else if (n == 1.0) {
         return 1;
      } else {
         return (1.0 / n) * harmonicRecursive(n - 1);
      }
   }

   // Write the harmonicIterative method
   public static double harmonicIterative(int n) {
      double total = 1;
      if (n < 1.0) {
         throw new IllegalArgumentException();
      } else if (n == 1.0) {
         return total;
       } else {
         for (double i = n; i > 0; i--) {
            total = total * (1.0 / i);
         }
      }
      return total;
   }


}