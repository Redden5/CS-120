package Week7.Lecture;

import java.util.Arrays;

public class ArrayArguments {

    public static void modify(String[] args) {
        args[0] = "husnu";
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(args));
        modify(args);
    }
}
