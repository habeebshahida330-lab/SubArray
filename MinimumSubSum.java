
public class MinimumSubSum {
    public static void main(String[] args) {

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int minSum = arr[0];
        String result = "";

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            StringBuilder sub = new StringBuilder();

            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                sub.append(arr[j]).append(" ");

                if (sum < minSum) {
                    minSum = sum;
                    result = sub.toString();
                }
            }
        }

        System.out.println("Minimum Subarray: " + result);
        System.out.println("Minimum Sum = " + minSum);
    }
}
