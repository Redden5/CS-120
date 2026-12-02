package Week2;

//This import will allow us to get input from the user.
import java.util.Scanner;

/**
 * Brandon Redden 1/19/2024
 * This program will get input from the user on how many
 * miles their trip was and how many gallons of gas they used
 * to complete it and store them into variables. Then it will
 * calculate their mpg, store it into a variable and display it
 * to the user.
 */

public class Mileage {
    public static void main(String[] args) {
        //This will allow us to utilize the scanner.
        Scanner keyboard = new Scanner(System.in);

        System.out.println("This program will calculate your MPG on your trip.");
        //Prompt and read in the miles driven from the user, stored in 'miles'
        System.out.println("Enter miles driven");
        double miles = keyboard.nextDouble();
        //Prompt and read in the gallons used by the user, stored in 'gallons'
        System.out.println("Enter the amount of gallons used");
        double gallons = keyboard.nextDouble();
        //Calculated the mpg and store it into the 'mpg' variable
        double mpg = miles/gallons;
        //Display the mpg.
        System.out.println("You averaged " + mpg + "MPG on your trip.");

    }
}
