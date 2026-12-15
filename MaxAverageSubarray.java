import java.util.Arrays;

public class MaxAverageSubarray {
    public static void main(String[] args) {
        int[] arr = {1, 12, -5, -6, 50, 3};

        int start = 0;
        int end = 0;
        double maxAverage = Double.NEGATIVE_INFINITY;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                double average = (double) sum / (j - i + 1);

                if (average > maxAverage) {
                    maxAverage = average;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Subarray: " + Arrays.toString(Arrays.copyOfRange(arr, start, end + 1)));
        System.out.printf("Maximum average: %.2f%n", maxAverage);
    }
}
