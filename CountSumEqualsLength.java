import java.util.HashMap;
import java.util.Map;

public class CountSumEqualsLength {
    public static void main(String[] args) {
        int[] arr = {1, 0, 2, 1, 3, -1};
        long count = 0;
        int transformedPrefix = 0;
        Map<Integer, Integer> frequencies = new HashMap<>();
        frequencies.put(0, 1);

        // sum == length is equivalent to a zero-sum subarray of (value - 1).
        for (int value : arr) {
            transformedPrefix += value - 1;
            int seen = frequencies.getOrDefault(transformedPrefix, 0);
            count += seen;
            frequencies.put(transformedPrefix, seen + 1);
        }

        System.out.println("Subarrays whose sum equals their length: " + count);
    }
}
