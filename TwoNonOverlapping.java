
public class TwoNonOverlapping {
    public static void main(String[] args) {

        int[] arr = {1, 2, -1, 3, 4, -2, 5};

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {

                int sum1 = 0;

                for (int k = i; k <= j; k++) {
                    sum1 += arr[k];
                }

                for (int x = j + 1; x < arr.length; x++) {

                    int sum2 = 0;

                    for (int y = x; y < arr.length; y++) {
                        sum2 += arr[y];

                        maxSum = Math.max(maxSum, sum1 + sum2);
                    }
                }
            }
        }

        System.out.println("Maximum Sum = " + maxSum);
    }
}
