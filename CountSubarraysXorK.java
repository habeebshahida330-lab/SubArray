import java.util.HashMap;
import java.util.Map;

public class CountSubarraysXorK {
    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 6, 4};
        int k = 6;
        long count = 0;
        int prefixXor = 0;
        Map<Integer, Integer> frequencies = new HashMap<>();
        frequencies.put(0, 1);

        for (int value : arr) {
            prefixXor ^= value;
            int needed = prefixXor ^ k;
            count += frequencies.getOrDefault(needed, 0);
            frequencies.put(prefixXor, frequencies.getOrDefault(prefixXor, 0) + 1);
        }

        System.out.println("Subarrays with XOR equal to " + k + ": " + count);
    }
}
