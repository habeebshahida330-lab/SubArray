
public class LongestNegative {
    public static void main(String[] args) {

        int[] arr = {-2, -1, -3, 4, -1, -2, -1, -5, 4};

        int maxLength = 0;
        int start = -1, end = -1;

        for (int i = 0; i < arr.length; i++) {
            int length = 0;

            for (int j = i; j < arr.length; j++) {

                if (arr[j] < 0) {
                    length++;

                    if (length > maxLength) {
                        maxLength = length;
                        start = i;
                        end = j;
                    }
                } else {
                    break;
                }
            }
        }

        System.out.println("Longest Negative Subarray:");

        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\nLength = " + maxLength);
    }
}
