
public class LongestKOdd {
    public static void main(String[] args) {

        int[] arr = {2, 2, 1, 2, 1, 1, 2};
        int k = 1;

        int left = 0;
        int oddCount = 0;
        int maxLength = 0;

        for (int right = 0; right < arr.length; right++) {

            if (arr[right] % 2 != 0) {
                oddCount++;
            }

            while (oddCount > k) {

                if (arr[left] % 2 != 0) {
                    oddCount--;
                }

                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        System.out.println("Longest Subarray Length = " + maxLength);
    }
}
