package Week3;


import java.util.Random;
import java.util.Scanner;

/**
 * This program asks users about them and provide discount
 * based on their information.
 */

public class GasStation {
    /**
     * It asks the name of the users and do the math and provide discount.
     *
     * @param args
     */
    public static void main(String[] args) {

        final double TAX_RATE = 0.08;
        double discount = 0;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter your promotion code");
        int code = in.nextInt();
        in.nextLine();
        System.out.println(code);

        Random rand = new Random();
        int promotion = rand.nextInt(100);
        if (code < 0) {
            System.out.println("Invalid code");
            System.out.println("No discount");
        } else if (code == promotion) {
            System.out.println("10% discount");
            discount = discount + 0.1;
        } else {
            if (code < 10) {
                System.out.println("1% discount");
                discount = discount + 0.01;
            } else if (code < 20) {
                System.out.println("2% discount");
                discount = discount + 0.02;
            } else if (code < 30) {
                System.out.println("3% discount");
                discount = discount + 0.03;
            } else if (code < 40) {
                System.out.println("4% discount");
                discount = discount + 0.04;
            } else {
                System.out.println("5% discount");
                discount = discount + 0.05;
            }
        }

        System.out.println("Enter your group");
        char groupCode = in.nextLine().toUpperCase().charAt(0);

        switch (groupCode) {
            case 'A':
                System.out.println("1% discount");
                discount = discount + 0.01;
                break;
            case 'B':
                System.out.println("2% discount");
                discount = discount + 0.02;
                break;
            case 'C':
            case 'D':
                System.out.println("3% discount");
                discount = discount + 0.03;
                break;
            default:
                System.out.println("No discount");
                break;
        }

        System.out.println("Enter your name: ");
        String name = in.nextLine();
        if (name.equalsIgnoreCase("Brandon") || name.equalsIgnoreCase("Elise")) {
            System.out.println("10% Discount");
            discount = discount + 0.1;
        } else if (name.length() >= 6 && name.substring(2, 5).equalsIgnoreCase("esa")) {
            System.out.println("10% discount");
            discount = discount + 0.1;
        } else {
            if (!name.equals("")) ;
            System.out.println("1% Discount");
            discount = discount + 0.1;
        }

        System.out.println("Enter the receipt amount");
        double cost = Math.abs(in.nextDouble());
        in.nextLine();

        //Print the amount
        System.out.println("The discount amount is: " + discount);

        //Total Cost
        cost = cost - cost * discount;

        //Print the needed payment amount
        System.out.printf("The amount is \t%.2f\n", (cost + cost * TAX_RATE));
        String output = String.format("The amount is \t%.2f\n", (cost + cost * TAX_RATE));
        System.out.println(output);
    }
}
