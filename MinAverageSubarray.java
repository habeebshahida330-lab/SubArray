import java.util.Arrays;

public class MinAverageSubarray {
    public static void main(String[] args) {
        int[] arr = {1, 12, -5, -6, 50, 3};

        int start = 0;
        int end = 0;
        double minAverage = Double.POSITIVE_INFINITY;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                double average = (double) sum / (j - i + 1);

                if (average < minAverage) {
                    minAverage = average;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Subarray: " + Arrays.toString(Arrays.copyOfRange(arr, start, end + 1)));
        System.out.printf("Minimum average: %.2f%n", minAverage);
    }
}
