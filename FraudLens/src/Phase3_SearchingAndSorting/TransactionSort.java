
package Phase3_SearchingAndSorting;

public class TransactionSort {

    // Merge sort for transaction IDs
    public static void mergeSort(String[] data) {
        if (data.length < 2) {
            return;
        }

        int mid = data.length / 2;

        String[] left = new String[mid];
        String[] right = new String[data.length - mid];

        System.arraycopy(data, 0, left, 0, mid);
        System.arraycopy(data, mid, right, 0, right.length);

        mergeSort(left);
        mergeSort(right);

        merge(left, right, data);
    }

    private static void merge(
            String[] left, String[] right, String[] result) {

        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i].compareTo(right[j]) <= 0) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }

        while (i < left.length) {
            result[k++] = left[i++];
        }

        while (j < right.length) {
            result[k++] = right[j++];
        }
    }

    // Merge sort for transaction amounts
    public static void mergeSort(double[] data) {
        if (data.length < 2) {
            return;
        }

        int mid = data.length / 2;

        double[] left = new double[mid];
        double[] right = new double[data.length - mid];

        System.arraycopy(data, 0, left, 0, mid);
        System.arraycopy(data, mid, right, 0, right.length);

        mergeSort(left);
        mergeSort(right);

        merge(left, right, data);
    }

    private static void merge(
            double[] left, double[] right, double[] result) {

        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }

        while (i < left.length) {
            result[k++] = left[i++];
        }

        while (j < right.length) {
            result[k++] = right[j++];
        }
    }
}
