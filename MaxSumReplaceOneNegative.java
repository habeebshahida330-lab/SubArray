public class MaxSumReplaceOneNegative {
    public static void main(String[] args) {
        int[] arr = {1, -2, 0, 3, -4, 5};
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                for (int replacement = i; replacement <= j; replacement++) {
                    if (arr[replacement] >= 0) continue;

                    int sum = 0;
                    for (int x = i; x <= j; x++) {
                        sum += x == replacement ? 0 : arr[x];
                    }
                    maxSum = Math.max(maxSum, sum);
                }

                int originalSum = 0;
                for (int x = i; x <= j; x++) originalSum += arr[x];
                maxSum = Math.max(maxSum, originalSum);
            }
        }

        System.out.println("Maximum sum after replacing one negative element with zero: " + maxSum);
    }
}
