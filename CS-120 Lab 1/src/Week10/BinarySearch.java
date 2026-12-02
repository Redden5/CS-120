package Week10;

public class BinarySearch implements Searching{


    @Override
    public int search(int[] numbersToSearch, int numberToSearchFor) {
        int left = 0;
        int right = numbersToSearch.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (numbersToSearch[mid] == numberToSearchFor) {
                return mid;
            }

            //This if-else statement determines which side of the mid
            //variable the target number is on and changes our search
            //range to keep the target number inside.
            if (numbersToSearch[mid] < numberToSearchFor) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

}
