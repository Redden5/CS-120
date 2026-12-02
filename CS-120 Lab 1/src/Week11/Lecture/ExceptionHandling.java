package Week11.Lecture;

import java.util.Scanner;

public class ExceptionHandling {

    public static void main(String[] args) throws NotCorrectInputException {

        Scanner in = new Scanner(System.in);
        readInput(in);


    }

    private static double readInput(Scanner in) throws NotCorrectInputException{
        double toReturn = 0;
        int i = 0;
        do {
            System.out.println("Enter a positive number or 0");
            try {
                toReturn = Double.parseDouble(in.nextLine());
                if (toReturn < 0) {
                    throw new Exception();
                }
            } catch (Exception e) {
                System.out.println("Not a number");
            }

            i++;
        } while (i < 5);
        if (i == 5 && toReturn < 0) {
            throw new NotCorrectInputException();
        }
        return toReturn;
    }
}


