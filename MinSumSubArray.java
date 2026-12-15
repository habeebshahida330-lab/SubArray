public class MinSumSubArray {
    
    public static void main(String[] args) {

        int[] arr = {1, 2, 3};
        int n = arr.length;
        int min=Integer.MAX_VALUE;
        

        for (int i = 0; i < n; i++) {
            
            for (int j = i; j < n; j++) {
                int sum=0;

                 

                for (int k = i; k <= j; k++) {
                    
                    sum += arr[k];

                  
                }
                min=Math.min(min,sum);
               
            }
        }
         System.out.println("MINIMIUM:"+min);
    }

    
}
