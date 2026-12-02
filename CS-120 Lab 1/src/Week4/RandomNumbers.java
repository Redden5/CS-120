package Week4;

import java.util.Random;

public class RandomNumbers {
    public static void main(String[] args) {

        Random rand = new Random();
        System.out.println(rand.nextInt());
        System.out.println(rand.nextDouble());
        System.out.println(rand.nextFloat());
        System.out.println(rand.nextInt(90));

        int n = 10;
        for(int i = 0; i < n; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println(i);


            A: for (int x = 0; x < n; x++) {
                for (int j = 0; j < n; j++) {
                    if (x * j == 10) {
                        break A;
                    }
                    System.out.println(i * j + "");
                }
            }
        }
    }
}
