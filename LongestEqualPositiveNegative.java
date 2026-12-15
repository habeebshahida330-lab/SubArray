import java.util.HashMap;
import java.util.Map;

public class LongestEqualPositiveNegative {
    public static void main(String[] args) {
        int[] arr = {1, -2, 3, -4, 0, 5, -6, -1};

        // Zero contributes neither a positive nor a negative element.
        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);
        int balance = 0;
        int bestStart = -1;
        int bestEnd = -1;
        int bestLength = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) balance++;
            else if (arr[i] < 0) balance--;

            if (firstIndex.containsKey(balance)) {
                int start = firstIndex.get(balance) + 1;
                int length = i - firstIndex.get(balance);
                if (length > bestLength) {
                    bestLength = length;
                    bestStart = start;
                    bestEnd = i;
                }
            } else {
                firstIndex.put(balance, i);
            }
        }

        if (bestLength == 0) {
            System.out.println("No non-empty subarray has equal positive and negative counts.");
        } else {
            System.out.print("Longest subarray with equal positive and negative counts: ");
            for (int i = bestStart; i <= bestEnd; i++) {
                System.out.print(arr[i] + (i == bestEnd ? "" : " "));
            }
            System.out.println("\nLength: " + bestLength);
        }
    }
}
