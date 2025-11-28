package Map;

import java.security.KeyStore.Entry;
import java.util.HashMap;
import java.util.Map;

public class BasicPrg {
    public static void main(String[] args) {
        Map<Integer,String> arr=new HashMap<>();
        arr.put(1, "Aman");
        arr.put(2, "vibhor");
        arr.put(3, "Mohit");
        arr.put(5, "Rohit");
        arr.put(4, "Aaryn");

        for(Map.Entry<Integer,String> e:arr.entrySet()){
            System.out.println(e);
        }
    }
}
