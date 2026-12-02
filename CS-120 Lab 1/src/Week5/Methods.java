package Week5;

import java.util.Scanner;

public class Methods {
    public static void main(String[] args) {
        /*
        double first = 10;
        double second = 20;
        double result = multiplication(first, second);
        System.out.println(result);
        StringBuilder str = new StringBuilder("hello");
        System.out.println("I am " + str + " in main method");
        modifyString(str);
        System.out.println("I am " + str + " in main method");
        */
        Scanner in = new Scanner(System.in);
        System.out.println("Enter input");
        String input = in.nextLine();
        System.out.println(checkType(input));
        if (checkType(input).equals("integer")) {
            int inputInt = Integer.parseInt(input);
            if (inputInt > 0) {
                System.out.println(fibonacci(inputInt));
            }
        } else {
            System.out.println("No fibonacci for negative or 0");
        }

    }

    private static int fibonacci(int inputInt) {
        if (inputInt <= 0) {
            throw new UnsupportedOperationException();
        }
        if (inputInt == 1 || inputInt == 2) {
            return 1;
        }
        int first = 1;
        int second = 1;
        for (int i = 3; i < inputInt; i++) {
            int sum = first + second;
            first = second;
            second = sum;
        }
        return second;
    }

    /**
     * This method checks the type of user input.
     * @param input : is String that user enters.
     * @return : is String for the type of the input.
     */
    private static String checkType(String input) {
        try{
            Integer.parseInt(input);
            return "integer";
        } catch (NumberFormatException e){

        }
        try{
            Double.parseDouble(input);
            return "double";
        } catch (NumberFormatException e){

        }
        return "string";
    }

    /**
     * This method is just an example to show why string is not modified in the method.
     * @param str : is a string input for the test.
     */
    private static void modifyString(String str) {
        System.out.println("I am " + str + " in modifyString method");
        str = "hi";
        System.out.println("I am " + str + " in modifyString method");
    }

    /**
     * This method shows how objects can be modified in a method.
     * @param str : StringBuilder test
     */
    private static void modifyString(StringBuilder str) {
        System.out.println("I am " + str + " in modifyString method");
        str.append("hi");
        System.out.println("I am " + str + " in modifyString method");
    }

    /**
     * This is for the integer multiplication.
     * @param first : int
     * @param second : int
     * @return
     */
    private static int multiplication(int first, int second) {
        return first * second;
    }

    /**
     * This is for the double multiplication.
     * @param first : double
     * @param second : double
     * @return
     */
    private static double multiplication(double first, double second) {
        return first * second;
    }
}
