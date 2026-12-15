
import java.util.HashMap;

public class DivisibleSubarrays {
    public static void main(String[] args) {

        int[] arr = {4, 5, 0, -2, -3, 1};
        int k = 5;

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int count = 0;

        map.put(0, 1);

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            int rem = ((sum % k) + k) % k;

            count += map.getOrDefault(rem, 0);

            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }

        System.out.println("Divisible Subarrays Count = " + count);
    }
}
