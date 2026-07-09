import java.util.HashMap;

public class largestSubarray {
    public static void main(String[] args) {

        int arr[] = {0, 0, 1, 0, 1, 1, 0};

        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0, max = 0;

        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {
            sum += (arr[i] == 0) ? -1 : 1;

            if (map.containsKey(sum))
                max = Math.max(max, i - map.get(sum));
            else
                map.put(sum, i);
        }

        System.out.println(max);
    }
}