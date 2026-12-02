package Week8.Lecture;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class DayTest {
    public static void main(String[] args) {
        Day day = Day.valueOf("MONDAY");
        System.out.println(day);
        System.out.println(day.ordinal());

        Scanner in = new Scanner(System.in);
        System.out.println("Enter a day: ");
        try {
            String input = in.nextLine();
            Day dy = Day.valueOf(input.trim().toUpperCase(Locale.ROOT));
            if (dy == Day.MONDAY) {
                System.out.println("You entered Monday");
            } else {
                System.out.println("You entered something other than Monday");
            }
            switch (dy) {
                case MONDAY -> System.out.println("Happy new week");
                case TUESDAY -> System.out.println("Taco Tuesday");
                case WEDNESDAY -> System.out.println("Hump Day");
                case THURSDAY -> System.out.println("Oh it is a good day");
                case FRIDAY -> System.out.println("It is the end of the week");
                default -> System.out.println("Enjoy your weekend");
            }
        }catch (IllegalArgumentException e) {
            System.out.println("You entered a non day value.");
        }

        Day [] days = Day.values();
        System.out.println(Arrays.toString(days));
    }
}
