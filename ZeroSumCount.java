
import java.util.HashMap;

public class ZeroSumCount {
    public static void main(String[] args) {

        int[] arr = {1, -1, 2, -2, 3};

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int count = 0;

        map.put(0, 1);

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if (map.containsKey(sum)) {
                count += map.get(sum);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("Zero Sum Subarrays Count = " + count);
    }
}
