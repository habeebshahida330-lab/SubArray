
import java.util.HashMap;

public class LongestSubarrayK {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 1, 1, 1, 1};
        int k = 6;

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;

        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            int rem = sum - k;

            if (map.containsKey(rem)) {
                int length = i - map.get(rem);
                maxLength = Math.max(maxLength, length);
            }

            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        System.out.println("Longest Subarray Length = " + maxLength);
    }
}
