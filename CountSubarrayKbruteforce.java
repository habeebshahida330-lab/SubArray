public class CountSubarrayKbruteforce {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        int n=arr.length;
        int target=20;
        int count=0;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                if(sum==target){
                    count++;

                }
            }
        }
        System.out.println(count+"");
    }
    
}
