public class Occurence {

    public static int firstOccurence(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (target == arr[mid]) {
                ans = mid;
                right = mid - 1;   // First occurrence ke liye left side search
            } else if (target > arr[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static int lastOccurence(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (target == arr[mid]) {
                ans = mid;
                left = mid + 1;    // Last occurrence ke liye right side search
            } else if (target > arr[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static int totalOccurence(int[] arr, int target) {

        int first = firstOccurence(arr, target);

        if (first == -1) {   // Target present nahi hai
            return 0;
        }

        int last = lastOccurence(arr, target);

        return last - first + 1;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 3, 3, 3, 3, 3, 3, 4, 5, 11, 13, 17, 18, 29, 30, 31, 37, 39};

        int target = 3;

        System.out.println("First Occurrence = " + firstOccurence(arr, target));
        System.out.println("Last Occurrence = " + lastOccurence(arr, target));
        System.out.println("Total Occurrence = " + totalOccurence(arr, target));
    }
}