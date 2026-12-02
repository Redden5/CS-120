package Week4;

import java.util.Scanner;

public class LoopExercise {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = 0;
        boolean stringFlag = true;

        do {
            System.out.println("Enter the number you want to find upto sum");
            String input = in.nextLine();
            try {
                n = Integer.parseInt(input);
                if (n >= 0) {
                    break;
                }
            } catch (NumberFormatException e) {
                stringFlag = true;
            }
        } while (stringFlag);

        int i = 0;
        int sum = 0;
        while (i < n){
            sum = sum + i;
            i++;
        }
        System.out.println(sum);
    }
}
