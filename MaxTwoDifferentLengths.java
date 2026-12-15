public class MaxTwoDifferentLengths {
    public static void main(String[] args) {
        int[] arr = {1, 2, -1, 3, 4, -2, 5};
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int sum1 = 0;
                for (int k = i; k <= j; k++) {
                    sum1 += arr[k];
                }

                int length1 = j - i + 1;
                for (int p = j + 1; p < arr.length; p++) {
                    for (int q = p; q < arr.length; q++) {
                        int length2 = q - p + 1;
                        if (length1 == length2) {
                            continue;
                        }

                        int sum2 = 0;
                        for (int k = p; k <= q; k++) {
                            sum2 += arr[k];
                        }
                        maxSum = Math.max(maxSum, sum1 + sum2);
                    }
                }
            }
        }

        System.out.println("Maximum sum of two non-overlapping subarrays of different lengths: " + maxSum);
    }
}
