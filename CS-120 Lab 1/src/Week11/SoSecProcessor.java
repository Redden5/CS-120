package Week11;

import java.util.Scanner;

public class SoSecProcessor {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String answer = "y";

        do {
            System.out.println("Enter name: ");
            String name = scanner.nextLine();
            System.out.println("Enter ssn: ");
            String ssn = scanner.nextLine();

            try {
                if (isValid(ssn)) {
                    System.out.println(name + " " + ssn + " " + "is valid.");
                    System.out.println("Continue?");
                    answer = scanner.nextLine();
                }
            } catch (SoSecException e) {
                System.out.println(e.getMessage());
                System.out.println("Continue?");
                answer = scanner.nextLine();
            }
        } while (answer.equalsIgnoreCase("y"));

    }

    static boolean isValid(String ssn) throws SoSecException {

        String errorMessage = null;
        boolean returnFlag = true;
        if (ssn.charAt(0) != '0') {
            if (ssn.length() == 11) {
                if (ssn.charAt(3) == '-' && ssn.charAt(6) == '-') {
                    for (int i = 0; i < ssn.length(); i++) {
                        if (!Character.isDigit(ssn.charAt(i)) && ssn.charAt(i) != '-') {
                            returnFlag = false;
                            errorMessage = "contains a character that is not a digit.";
                        }
                    }

                    boolean sameDigit = true;
                    int intHolder = ssn.charAt(0);
                    for (int i = 0; i < ssn.length(); i++) {
                        if (Character.isDigit(ssn.charAt(i))) {
                            if (ssn.charAt(i) != intHolder) {
                                sameDigit = false;
                            }
                        }
                    }
                    if (sameDigit) {
                        returnFlag = false;
                        errorMessage = "all digits are the same number.";
                    }

                } else {
                    returnFlag = false;
                    errorMessage = "dashes at wrong positions.";
                }
            } else {
                returnFlag = false;
                errorMessage = "wrong number of characters.";
            }
        } else {
            returnFlag = false;
            errorMessage = "starts with 0.";
        }

        if (!returnFlag) {
            throw new SoSecException(errorMessage);
        }
        return returnFlag;
    }
}
