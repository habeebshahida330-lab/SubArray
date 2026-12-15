public class MaxSumAtMostK {
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, -4, 3, 2};
        int k = 3;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length && j - i + 1 <= k; j++) {
                sum += arr[j];
                maxSum = Math.max(maxSum, sum);
            }
        }

        System.out.println("Maximum sum of a subarray containing at most " + k + " elements: " + maxSum);
    }
}
