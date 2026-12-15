public class MaxThreeSubarraysK {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 2, 6, 7, 5, 1};
        int k = 2;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i + k <= arr.length; i++) {
            int sum1 = 0;
            for (int x = i; x < i + k; x++) sum1 += arr[x];

            for (int j = i + k; j + k <= arr.length; j++) {
                int sum2 = 0;
                for (int x = j; x < j + k; x++) sum2 += arr[x];

                for (int p = j + k; p + k <= arr.length; p++) {
                    int sum3 = 0;
                    for (int x = p; x < p + k; x++) sum3 += arr[x];
                    maxSum = Math.max(maxSum, sum1 + sum2 + sum3);
                }
            }
        }

        System.out.println("Maximum sum of three non-overlapping subarrays of size " + k + ": " + maxSum);
    }
}
