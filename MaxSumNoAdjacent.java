public class MaxSumNoAdjacent {
    public static void main(String[] args) {
        int[] arr = {5, 5, 10, 100, 10, 5};

        int include = arr[0];
        int exclude = 0;

        for (int i = 1; i < arr.length; i++) {
            int nextInclude = exclude + arr[i];
            int nextExclude = Math.max(include, exclude);
            include = nextInclude;
            exclude = nextExclude;
        }

        System.out.println("Maximum sum with no adjacent elements selected: " + Math.max(include, exclude));
    }
}
