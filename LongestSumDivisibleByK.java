import java.util.HashMap;
import java.util.Map;

public class LongestSumDivisibleByK {
    public static void main(String[] args) {
        int[] arr = {2, 7, 6, 1, 4, 5};
        int k = 3;
        if (k == 0) {
            throw new IllegalArgumentException("K must be non-zero.");
        }
        int divisor = Math.abs(k);

        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);
        int prefixSum = 0;
        int bestStart = -1;
        int bestEnd = -1;
        int bestLength = 0;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];
            int remainder = Math.floorMod(prefixSum, divisor);
            if (firstIndex.containsKey(remainder)) {
                int length = i - firstIndex.get(remainder);
                if (length > bestLength) {
                    bestLength = length;
                    bestStart = firstIndex.get(remainder) + 1;
                    bestEnd = i;
                }
            } else {
                firstIndex.put(remainder, i);
            }
        }

        if (bestLength == 0) {
            System.out.println("No non-empty subarray has a sum divisible by " + k + ".");
        } else {
            System.out.print("Longest subarray with sum divisible by " + k + ": ");
            for (int i = bestStart; i <= bestEnd; i++) {
                System.out.print(arr[i] + (i == bestEnd ? "" : " "));
            }
            System.out.println("\nLength: " + bestLength);
        }
    }
}
