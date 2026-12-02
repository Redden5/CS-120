package Week7.Lecture;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Sorting {

    public static void main(String[] args) {
        int array [] = {0, -1, 4, 7, 8, 90, 34};
        System.out.println(Arrays.toString(array));
        Arrays.sort(array);
        System.out.println(Arrays.toString(array));

        List<String> list = Arrays.asList("husnu", "esat", "fatma", "elif");
        ArrayList listObject = new ArrayList();
        listObject.add(1);
        listObject.add("husnu");
        listObject.add('c');

        ArrayList<ArrayList<Integer>> listsofList = new ArrayList<>();

        int [][] multiDimension = new int [5][1]; //How to create arrays inside arrays.
        multiDimension [0] = new int [3];
        multiDimension [1] = new int [5];
        multiDimension [2] = new int [10];
        for (int i = 0; i < multiDimension.length; i++) {
            for (int j = 0; j < multiDimension[i].length; j++) {
                System.out.print(multiDimension[i][j]);

            }

        }
    }
}
