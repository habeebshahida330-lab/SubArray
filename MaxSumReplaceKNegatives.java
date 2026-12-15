public class MaxSumReplaceKNegatives {
    public static void main(String[] args) {
        int[] arr = {1, -2, 3, -4, 5, -1, 2};
        int k = 2;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int negativeCount = 0;
                int sum = 0;
                for (int x = i; x <= j; x++) {
                    if (arr[x] < 0 && negativeCount < k) {
                        negativeCount++;
                    } else {
                        sum += arr[x];
                    }
                }
                maxSum = Math.max(maxSum, sum);
            }
        }

        System.out.println("Maximum sum after replacing at most " + k + " negative elements with zero: " + maxSum);
    }
}
