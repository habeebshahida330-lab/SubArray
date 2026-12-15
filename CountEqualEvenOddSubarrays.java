public class CountEqualEvenOddSubarrays {
    public static void main(String[] args) {
        int[] arr = {2, 1, 4, 3, 6, 5};
        long count = 0;

        // Treat each even as +1 and each odd as -1; equal counts mean prefix sum repeats.
        java.util.Map<Integer, Integer> frequencies = new java.util.HashMap<>();
        frequencies.put(0, 1);
        int balance = 0;

        for (int value : arr) {
            balance += value % 2 == 0 ? 1 : -1;
            int seen = frequencies.getOrDefault(balance, 0);
            count += seen;
            frequencies.put(balance, seen + 1);
        }

        System.out.println("Subarrays with equal even and odd counts: " + count);
    }
}
