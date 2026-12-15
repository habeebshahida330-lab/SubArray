public class CountOddSubarrays {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 5, 7, 4};
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                continue;
            }

            int length = 0;
            for (int j = i; j < arr.length && arr[j] % 2 != 0; j++) {
                length++;
                count++;
            }
        }

        System.out.println("Number of subarrays containing only odd numbers: " + count);
    }
}
