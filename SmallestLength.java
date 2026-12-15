public class SmallestLength {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int target = 7;
        int n = arr.length;

        int minLength = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            for (int j = i; j < n; j++) {

                int sum = 0;

                for (int k = i; k <= j; k++) {
                    sum += arr[k];
                }

                int length = j - i + 1;

                if (sum > target && length < minLength) {
                    minLength = length;
                }
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            System.out.println("No subarray found");
        } else {
            System.out.println("Minimum Length = " + minLength);
        }
    }
}