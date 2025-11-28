import java.util.ArrayList;
import java.util.Iterator;

class BasicPrograme{
    public static void main(String[] args) {
        ArrayList<Integer> arrayList=new ArrayList<>();

        // Adding 5 elemets
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);

        // now iterating the ArrayList using simple Loop
        for(int i=0;i<arrayList.size();i++){
            System.out.println("Elements are :"+arrayList.get(i));
        }

        // now iterating the ArrayList using ForEach Loop
        for(Integer i:arrayList){
            System.out.println("Elements are :"+i);
        }

        // now iterating the ArrayList using Iterator
        Iterator<Integer> iterator=arrayList.iterator();
        while(iterator.hasNext()){
            System.out.println("Elements are :"+iterator.next());
        }
    }
}