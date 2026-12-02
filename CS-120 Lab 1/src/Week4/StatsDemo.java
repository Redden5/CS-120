package Week4;

import java.io.*;
import java.text.DecimalFormat;
import java.util.Scanner;
// TASK #3 Add the file I/O import statement here

/**
 * This class reads numbers from a file, calculates the mean and standard
 * deviation, and writes the results to a file.
 */

public class StatsDemo {
   // TASK #3 Add the throws clause
   public static void main(String[] args) throws IOException {

      double mean = 0; // The average of the numbers
      double stdDev = 0; // The standard deviation
      double sum = 0; // The sum of the numbers
      int count = 0; // The number of numbers added
      String line; // To hold a line from the file
      double difference = 0; // The value and mean difference


      // Create an object of type Scanner
      Scanner keyboard = new Scanner(System.in);
      String fileName; // The user input file name

      // Prompt the user and read in the file name
      System.out.println("This program calculates " + "statistics on a file " + "containing a series of numbers");
      System.out.print("Enter the file name:  ");
      fileName = keyboard.nextLine();

      // ADD LINES FOR TASK #4 HERE
      // Create a FileReader object passing it the filename
      FileReader fr = new FileReader(fileName);
      // Create a BufferedReader object passing FileReader
      // object
      BufferedReader br = new BufferedReader(fr);
      // Perform a priming read to read the first line of
      // the file
      // Loop until you are at the end of the file
      // Convert the line to a double value and add the
      // value to sum
      // Increment the counter
      // Read a new line from the file
      while ((line = br.readLine()) != null) {
         double lineValue = Double.parseDouble(line);
         sum = sum + lineValue;
         count += 1;
      }
      // Close the input file
      br.close();
      fr.close();
      // Store the calculated mean
      mean = sum / count;

      // ADD LINES FOR TASK #5 HERE
      // Reconnect FileReader object passing it the
      // filename
      fr = new FileReader(fileName);
      // Reconnect BufferedReader object passing
      // FileReader object
      br = new BufferedReader(fr);
      // Reinitialize the sum of the numbers
      sum = 0;
      // Reinitialize the number of numbers added
      count = 0;
      // Perform a priming read to read the first line of
      // the file
      line = "";
      // Loop until you are at the end of the file
      // Convert the line into a double value and
      // subtract the mean
      // Add the square of the difference to the sum
      // Increment the counter
      // Read a new line from the file

      while ((line = br.readLine()) != null) {
         double lineValue = Double.parseDouble(line);
         difference = (lineValue - mean);
         stdDev = stdDev + Math.pow(difference, 2);
         difference = 0;
         count += 1;
      }

      // Close the input file
      br.close();
      fr.close();
      // Store the calculated standard deviation
      stdDev = Math.sqrt(stdDev / count);

      // ADD LINES FOR TASK #3 HERE
      // Create a FileWriter object using "Results.txt"
      FileWriter writer = new FileWriter("Results.txt", true);
      // Create a BufferedWriter object passing the writer object
      BufferedWriter bw = new BufferedWriter(writer);
      // Print the results to the output file
      String formattedMean = String.format("%.3f", mean);
      String formattedDev = String.format("%.3f", stdDev);
      bw.append("Mean = " + formattedMean);
      bw.append("\nStandard Deviation = " + formattedDev);
      // Close the output file
      bw.flush();
      bw.close();
      writer.close();
   }
}