package Week7.Lecture;

import java.util.Arrays;

public class ArrayTest {
    public static void main(String[] args) {
        int [] arrayOfInt = new int[10]; //Fixed size, cannot be changed.
        arrayOfInt[3] = 5;
        arrayOfInt[7] = -9;
        arrayOfInt[0] = 1;
        for (int i = 0; i < arrayOfInt.length; i++) {
            System.out.print(arrayOfInt[i] + " ");
        }
        System.out.println();

        int temp [] = new int[20];
        for (int i = 0; i < arrayOfInt.length; i++) {
            temp[i] = arrayOfInt[i];
        }
        arrayOfInt = temp; // Shallow Copy
        arrayOfInt[11] = -11;
        temp[12] = -12;
        for (int value: arrayOfInt) {
            System.out.print(value + " ");
        }
        System.out.println();

        System.out.println(Arrays.toString(temp));

        int deepCopyArray [] = new int[arrayOfInt.length];
        for (int i = 0; i < arrayOfInt.length; i++) {
            deepCopyArray[i] = arrayOfInt[i];
        }
    }
}
