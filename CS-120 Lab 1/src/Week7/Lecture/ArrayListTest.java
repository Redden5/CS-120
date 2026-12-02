package Week7.Lecture;

import java.util.ArrayList;
import java.util.Random;

public class ArrayListTest {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int n = 15;
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            list.add(rand.nextInt(n));
        }
        System.out.println(list);
        System.out.println(list.size());
        list.add(3, 20);
        System.out.println(list);
        list.set(3, 10);
        System.out.println(list);
        list.remove(Integer.valueOf(10));

    }
}
