package BinarySearch;

public class BinarySearch {
    public static int[] binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int count = 0;

        while (left <= right) {
            int mid = (left + right) / 2;
            count++;
            // System.out.println(target + " ?? " + arr[mid]);
            if (arr[mid] == target) {
                return new int[]{mid, count};
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return new int[]{-1, count};
    }
}
