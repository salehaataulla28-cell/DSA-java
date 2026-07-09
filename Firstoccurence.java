
public class Firstoccurence {
    public static int main(int arr[], int target) {
        int left = 0;
        int right = arr.length - 1;
        int result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (target == arr[mid]) {
                result = mid;
                right = mid - 1; // Continue searching in the left half
            } else if (target > arr[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;

    }   
    public static void main(String[] args) {
        int arr[] = {1, 2, 2, 2, 3, 4, 5};
        int target = 2;
        System.out.println("First occurrence of " + target + " is at index: " + main(arr, target));
    }

}
