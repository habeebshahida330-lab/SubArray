public class MaxAlternatingSignsSubarray {
    public static void main(String[] args) {
        int[] arr = {2, -3, 4, -1, 5, 6, -2, 3};
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int sum = arr[i];
            maxSum = Math.max(maxSum, sum);

            for (int j = i + 1; j < arr.length; j++) {
                int previousSign = Integer.compare(arr[j - 1], 0);
                int currentSign = Integer.compare(arr[j], 0);

                if (previousSign == 0 || currentSign == 0 || previousSign == currentSign) {
                    break;
                }

                sum += arr[j];
                maxSum = Math.max(maxSum, sum);
            }
        }

        System.out.println("Maximum sum of a subarray with alternating signs: " + maxSum);
    }
}
