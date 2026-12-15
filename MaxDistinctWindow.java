
import java.util.HashMap;

public class MaxDistinctWindow {
    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 3, 4, 2, 3};
        int k = 4;

        HashMap<Integer, Integer> map = new HashMap<>();

        int maxCount = 0;
        int start = 0;

        for (int i = 0; i < k; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        maxCount = map.size();

        for (int i = k; i < arr.length; i++) {

            int outgoing = arr[i - k];

            map.put(outgoing, map.get(outgoing) - 1);

            if (map.get(outgoing) == 0) {
                map.remove(outgoing);
            }

            int incoming = arr[i];

            map.put(incoming, map.getOrDefault(incoming, 0) + 1);

            if (map.size() > maxCount) {
                maxCount = map.size();
                start = i - k + 1;
            }
        }

        System.out.print("Window = ");

        for (int i = start; i < start + k; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\nDistinct Count = " + maxCount);
    }
}
