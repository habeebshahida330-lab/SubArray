
public class MaximumSubSum {
    public static void main(String[] args) {

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int maxSum = arr[0];
        String result = "";

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            StringBuilder sub = new StringBuilder();

            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                sub.append(arr[j]).append(" ");

                if (sum > maxSum) {
                    maxSum = sum;
                    result = sub.toString();
                }
            }
        }

        System.out.println("Maximum Subarray: " + result);
        System.out.println("Maximum Sum = " + maxSum);
    }
}
