import java.util.Arrays;

public class LongestAlternatingParity {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};

        int start = 0;
        int end = 0;
        int currentStart = 0;
        int maxLength = 1;

        for (int i = 1; i < arr.length; i++) {
            boolean previousIsEven = arr[i - 1] % 2 == 0;
            boolean currentIsEven = arr[i] % 2 == 0;

            if (previousIsEven == currentIsEven) {
                currentStart = i;
            } else {
                int currentLength = i - currentStart + 1;
                if (currentLength > maxLength) {
                    maxLength = currentLength;
                    start = currentStart;
                    end = i;
                }
            }
        }

        System.out.println("Longest alternating even-odd subarray: "
                + Arrays.toString(Arrays.copyOfRange(arr, start, end + 1)));
        System.out.println("Length: " + maxLength);
    }
}
