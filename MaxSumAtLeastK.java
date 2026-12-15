public class MaxSumAtLeastK {
    public static void main(String[] args) {
        int[] arr = {2, 1, -4, 5, -3, 2, 6};
        int k = 3;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                int length = j - i + 1;
                if (length >= k) {
                    maxSum = Math.max(maxSum, sum);
                }
            }
        }

        System.out.println("Maximum sum of a subarray containing at least " + k + " elements: " + maxSum);
    }
}
