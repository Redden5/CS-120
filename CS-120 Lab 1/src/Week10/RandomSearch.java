package Week10;

import java.util.Random;

public class RandomSearch implements Searching{

    @Override
    public int search(int[] numbersToSearch, int numberToSearchFor) {
        int toReturn = -1;
        for (int i = 0; i < 4; i++) {
            Random random = new Random(numbersToSearch.length);
            int randomIndex = random.nextInt(numbersToSearch.length);
            if (numbersToSearch[randomIndex] == numberToSearchFor) {
                toReturn = randomIndex;
            } else {
                toReturn =  -1;
            }
        }
        return toReturn;
    }
}
