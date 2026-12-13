
package Phase3_SearchingAndSorting;

public class TransactionSearch {

    // Linear Search: checks each transaction ID one by one
    public static int linearSearch(String[] ids, String target) {

        for (int i = 0; i < ids.length; i++) {
            if (ids[i].equals(target)) {
                return i;
            }
        }

        return -1;
    }

    // Binary Search: works only on a sorted array
    public static int binarySearch(String[] ids, String target) {

        int low = 0;
        int high = ids.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;
            int result = ids[mid].compareTo(target);

            if (result == 0) {
                return mid;
            } else if (result < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }
}
