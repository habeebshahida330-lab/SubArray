
public class MinSumK {
    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        int sum = 0;
        int minSum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        minSum = sum;

        for (int i = k; i < arr.length; i++) {
            sum = sum - arr[i - k] + arr[i];

            minSum = Math.min(minSum, sum);
        }

        System.out.println("Minimum Sum = " + minSum);
    }
}
