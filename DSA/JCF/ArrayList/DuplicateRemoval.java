import java.util.ArrayList;

public class DuplicateRemoval {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList=new ArrayList<>();

        // Adding the Elements
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(4);
        arrayList.add(5);
        arrayList.add(6);
        arrayList.add(6);

        // Removing the duplicate elements and adding on another List
        ArrayList<Integer> result=new ArrayList<>();
        for(Integer i:arrayList){
            if(!result.contains(i)){
                result.add(i);
            }
        }

        
    }
}
