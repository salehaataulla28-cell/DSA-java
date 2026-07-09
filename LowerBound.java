public class LowerBound {

    public static int lowerBound(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;
        int ans = arr.length;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] >= target) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 4, 5, 7};
        int target = 3;

        System.out.println("Lower Bound Index = " + lowerBound(arr, target));
    }
}
