public class EvenSubArray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3};
        int n = arr.length;

        for (int i = 0; i < n; i++) {

            for (int j = i; j < n; j++) {

                int sum = 0;

                for (int k = i; k <= j; k++) {
                    sum += arr[k];
                }

                if (sum % 2 == 0) {

                    System.out.print("Subarray: ");

                    for (int k = i; k <= j; k++) {
                        System.out.print(arr[k] + " ");
                    }

                    System.out.println("| Sum = " + sum);
                }
            }
        }
    }
}