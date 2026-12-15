public class StartingEndingIndices {
    public static void main(String[] args){
        int[] arr={1,2,3};
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                System.out.println("Starting indices:"+i);
                System.out.println("ending indices:"+j);
                System.out.println("Subarray:");
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+"");
                }
                System.out.println();
            }
        }
        System.out.println("total subarray:"+(n*(n+1)/2));
    }
    
}
