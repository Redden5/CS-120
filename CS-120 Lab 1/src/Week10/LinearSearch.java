package Week10;

public class LinearSearch implements Searching {

    @Override
    public int search(int[] numbersToSearch, int numberToSearchFor) {
        int matchingNumber = -1;
        for (int i = 0; i < numbersToSearch.length; i++) {
            if (numbersToSearch[i] == numberToSearchFor) {
                matchingNumber = i;
            }
        }
        return matchingNumber;
    }
}
