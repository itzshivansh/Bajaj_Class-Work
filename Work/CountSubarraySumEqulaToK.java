package Arrays;
import java.util.*;
public class CountSubarraySumEqulaToK {

    public static void main(String[] args){
        int arr[] = {1,1,1};
        int k=2;
        int count = 0 ; int sum=0;
        HashMap<Integer , Integer> map = new HashMap<>();
        map.put(0,1);
        for(int num : arr){
            sum+=num;
            if(map.containsKey(sum-k)){
                count+=map.get(sum-k);
            }
            map.put(sum , map.getOrDefault(sum , 0) +1);
        }
        System.out.println(count);
    }
}
