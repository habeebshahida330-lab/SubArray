import java.util.HashMap;

public class CountSubPreHash {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        int n=arr.length;
        int target=20;
        int sum=0;
        int count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);

        for(int i=0;i<n;i++){
            sum+=arr[i];
            int rem=sum-target;

            if(map.containsKey(rem)){
                count+=map.get(rem);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);

        }
        System.out.println(count+"");
    }
    
}
