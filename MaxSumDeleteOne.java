
public class MaxSumDeleteOne {
    public static void main(String[] args) {

        int[] arr = {1, -2, 0, 3};

        int noDelete = arr[0];
        int oneDelete = 0;
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            oneDelete = Math.max(noDelete, oneDelete + arr[i]);

            noDelete = Math.max(arr[i], noDelete + arr[i]);

            maxSum = Math.max(maxSum, Math.max(noDelete, oneDelete));
        }

        System.out.println("Maximum Sum = " + maxSum);
    }
}
