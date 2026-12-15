public class CountNegative {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1};
        int n=arr.length;
        
        int count=0;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                if(sum<0){
                    count++;
                }
            }
        }
        System.out.println("Negative Subarrays Count = " + count);

    }
    
    
}
