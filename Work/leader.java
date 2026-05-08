package Arrays;
import java.util.*;
public class leader {
    public static void main(String[] args){
        int arr[] = {10,22,12,3,0,6};
       List<Integer> list = new ArrayList<>();
        int n = arr.length-1;
        int max = Integer.MIN_VALUE;
        for(int i=n ; i >=0 ; i--){
            if(arr[i] > max){
                list.add(arr[i]);
                max = arr[i];
            }
        }
        Collections.reverse(list);
        System.out.println(list);
    }
    
}
