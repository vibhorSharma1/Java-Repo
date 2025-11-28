package HashSet;

import java.util.HashMap;
import java.util.HashSet;

public class Iterator {
    public static void main(String[] args) {
        int []arr={1,1,2,3,3,3,4,4,5,5,6,6,5,7,2,2,2,2};
        HashMap<Integer,Integer> result=new HashMap<>();
        for(Integer i:arr){
            result.put(i, result.getOrDefault(i, 0)+1);
        }
        System.out.println(result);
    }
}
