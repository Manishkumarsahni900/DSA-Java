package Sorting;

public class FindPeakElement {
    public static int findPeakElement(int[] arr) {
        int st = 0;
        int end = arr.length - 1;

        while (st < end) {
            int mid = st + (end - st) / 2;

            if (arr[mid] > arr[mid + 1]) {
                end = mid;
            } else {
                st = mid + 1;
            }
        }

        return st;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 5, 1};

        int result = findPeakElement(arr);

        System.out.println("Peak Element Index: " + result);
        System.out.println("Peak Element: " + arr[result]);
    }
}
