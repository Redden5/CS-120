package Week7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Average {

    Scanner keyboard = new Scanner(System.in);
    private int [] data = new int [4];
    private double mean;

    public int [] Average() {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Enter score number " + i);
            data [i] = keyboard.nextInt();
        }
        System.out.println(Arrays.toString(selectionSort(data)));
        System.out.println(calculatedMean(data));

        return data;
    };
    public int calculatedMean(int [] data){
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i];
        }
        return total / data.length;
    };

    public String toString(int [] data){
        selectionSort(data);
        mean = calculatedMean(data);
        String dataString = data.toString();
        return dataString + "\n" + mean;
    };

    public int [] selectionSort(int [] data){
        for (int i = 0; i < data.length; i++) {
            int index = i;
            for (int j = i +1; j < data.length; j++) {
                if (data[j] < data[i]) {
                        index = j;
                }
            }
            int smallerNumber = data[i];
            data[index] = data[i];
            data[i] = smallerNumber;
        }
        return data;
    };

}
