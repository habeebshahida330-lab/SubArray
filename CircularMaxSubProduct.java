public class CircularMaxSubProduct {
    public static void main(String[] args) {
        
        int[] arr={5,-3,5};
        int n=arr.length;

        int total=arr[0];

        int maxPro=arr[0];
        int currentMax=arr[0];

        int minPro=arr[0];
        int currentMin=arr[0];


        for(int i=0;i<n;i++){
            total+=arr[i];

            currentMax=Math.max(arr[i],currentMax*arr[i]);
            maxPro=Math.max(maxPro,currentMax);


            currentMin=Math.min(arr[i],currentMin*arr[i]);
            minPro=Math.min(minPro,currentMin);
        }
        
        int circularPro=total-minPro;

        if(maxPro<0){
            System.out.println("Maximum product:"+maxPro);
        }else{
            System.out.println("Maximum product:"+Math.max(maxPro,currentMax));
        }
        

    }
    
}
