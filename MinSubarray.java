public class MinSubarray{
    public static void main(String[] args) {

        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
        int n = arr.length;
        
        int minsum=Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
            minsum=Math.min(minsum,sum);
            }

            
            
        }
        System.out.println(""+minsum);

        
    }
}