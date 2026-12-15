public class CountEvenSubarrays {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 3, 6, 8};
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                continue;
            }

            int length = 0;
            for (int j = i; j < arr.length && arr[j] % 2 == 0; j++) {
                length++;
                count++;
            }
        }

        System.out.println("Number of subarrays containing only even numbers: " + count);
    }
}
