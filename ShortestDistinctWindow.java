import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ShortestDistinctWindow {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 2, 4, 1};

        Set<Integer> distinct = new HashSet<>();
        for (int value : arr) {
            distinct.add(value);
        }

        Map<Integer, Integer> frequencies = new HashMap<>();
        int left = 0;
        int bestStart = -1;
        int bestLength = arr.length + 1;

        for (int right = 0; right < arr.length; right++) {
            frequencies.put(arr[right], frequencies.getOrDefault(arr[right], 0) + 1);

            while (frequencies.size() == distinct.size()) {
                int length = right - left + 1;
                if (length < bestLength) {
                    bestLength = length;
                    bestStart = left;
                }

                int leftValue = arr[left];
                frequencies.put(leftValue, frequencies.get(leftValue) - 1);
                if (frequencies.get(leftValue) == 0) {
                    frequencies.remove(leftValue);
                }
                left++;
            }
        }

        if (bestStart == -1) {
            System.out.println("No subarray found.");
        } else {
            System.out.print("Shortest subarray containing every distinct element: ");
            for (int i = bestStart; i < bestStart + bestLength; i++) {
                System.out.print(arr[i] + (i == bestStart + bestLength - 1 ? "" : " "));
            }
            System.out.println("\nLength: " + bestLength);
        }
    }
}
