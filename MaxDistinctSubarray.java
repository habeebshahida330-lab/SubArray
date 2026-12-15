import java.util.HashSet;
import java.util.Set;

public class MaxDistinctSubarray {
    public static void main(String[] args) {
        int[] arr = {2, 1, 2, 3, 1, 4, 2};

        int bestStart = 0;
        int bestEnd = 0;
        int maxDistinct = 0;

        for (int i = 0; i < arr.length; i++) {
            Set<Integer> values = new HashSet<>();
            for (int j = i; j < arr.length; j++) {
                values.add(arr[j]);

                if (values.size() > maxDistinct) {
                    maxDistinct = values.size();
                    bestStart = i;
                    bestEnd = j;
                }
            }
        }

        System.out.print("Subarray with maximum distinct elements: ");
        for (int i = bestStart; i <= bestEnd; i++) {
            System.out.print(arr[i] + (i == bestEnd ? "" : " "));
        }
        System.out.println("\nDistinct element count: " + maxDistinct);
    }
}
