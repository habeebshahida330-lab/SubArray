
public class CountPositive {
    public static void main(String[] args) {

       int[] arr = {-2, 1, -3, 4, -1, 2, 1};

        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;

            for (int j = i; j < arr.length; j++) {
                sum += arr[j];

                if (sum > 0) {
                    count++;
                }
            }
        }

        System.out.println("Positive Subarrays Count = " + count);
    }
}
