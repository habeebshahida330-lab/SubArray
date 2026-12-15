public class EqualEndsSubarrays {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 2, 1};
        int count = 0;

        System.out.println("Subarrays whose first and last elements are equal:");

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    System.out.print("[ ");
                    for (int k = i; k <= j; k++) {
                        System.out.print(arr[k] + " ");
                    }
                    System.out.println("]");
                }
            }
        }

        System.out.println("Count: " + count);
    }
}
