
public class MaxNegativeSubarray {
    public static void main(String[] args) {

        int[] arr = {-5, -2, -8, -1, -4};

        int maxSum = arr[0];

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;

            for (int j = i; j < arr.length; j++) {
                sum += arr[j];

                if (sum > maxSum) {
                    maxSum = sum;
                }
            }
        }

        System.out.println("Maximum Subarray Sum = " + maxSum);
    }
}
