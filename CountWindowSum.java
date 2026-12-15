
public class CountWindowSum {
    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 1, 3, 2};

        int k = 3;
        int x = 6;

        int sum = 0;
        int count = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        if (sum > x) {
            count++;
        }

        for (int i = k; i < arr.length; i++) {

            sum = sum - arr[i - k] + arr[i];

            if (sum > x) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}
