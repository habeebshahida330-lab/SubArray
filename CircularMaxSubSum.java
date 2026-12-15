public class CircularMaxSubSum {
    public static void main(String[] args) {
        
        int[] arr={5,3,2};
        int n=arr.length;

        int total=arr[0];

        int maxSum=arr[0];
        int currentMax=arr[0];

        int minSum=arr[0];
        int currentMin=arr[0];


        for(int i=0;i<n;i++){
            total+=arr[i];

            currentMax=Math.max(arr[i],currentMax+arr[i]);
            maxSum=Math.max(maxSum,currentMax);


            currentMin=Math.min(arr[i],currentMin+arr[i]);
            minSum=Math.min(minSum,currentMin);
        }
        
        int circularSum=total-minSum;

        if(maxSum<0){
            System.out.println("Maximum sum:"+maxSum);
        }else{
            System.out.println("Maximum sum:"+Math.max(maxSum,currentMax));
        }
        

    }
    
}
